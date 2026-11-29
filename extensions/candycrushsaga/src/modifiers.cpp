/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, version 3.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 *
 * Additional term under GPLv3 Section 7(b): When conveying this material
 * or modified versions, preserve this notice and credit hxreborn for this
 * material in any Appropriate Legal Notices displayed by works containing it.
 */
#include "Redirects.h"

#include <android/log.h>
#include <dlfcn.h>
#include <jni.h>
#include <link.h>
#include <sys/mman.h>
#include <sys/stat.h>
#include <unistd.h>

#include <array>
#include <atomic>
#include <cstdint>
#include <cstring>
#include <limits>
#include <memory>

namespace {

constexpr char LOG_TAG[] = "hxCandyCrush";
#if CANDY_CRUSH_SODA
constexpr char GAME_LIBRARY[] = "libstritz.so";
constexpr size_t GAME_LIBRARY_SIZE = 84765280;
constexpr uintptr_t BUILD_ID_OFFSET = 0x2e0;
constexpr uintptr_t UNLOCK_SLOT = 0x60;
#else
constexpr char GAME_LIBRARY[] = "libcandycrushsaga.so";
constexpr size_t GAME_LIBRARY_SIZE = 83963536;
constexpr uintptr_t BUILD_ID_OFFSET = 0x2e0;
constexpr uintptr_t UNLOCK_SLOT = 0x18;
#endif
constexpr jint UNLOCK_SLOTS = 1;
constexpr jint ADD_MOVES = 2;
constexpr jint UNLOCK_LEVELS = 4;
constexpr jint SPEED_UP = 8;
constexpr jint TAP_PASS = 16;
constexpr jint AUTO_PASS = 32;
constexpr int EXTRA_MOVES = 50;
constexpr uintptr_t MOVE_LIMIT_SLOT = 0x4e26a00;
constexpr uintptr_t MOVE_LIMIT_GETTER = 0x31bb6e0;
constexpr uintptr_t MOVE_LIMIT_SETTER = 0x31bb758;
constexpr uintptr_t TRACKER_MOVE_LIMIT_RETURN = 0x324a5ec;
std::atomic<uintptr_t> activeBase{0};
#if CANDY_CRUSH_SODA
constexpr std::array<uint8_t, 16> BUILD_ID = {
    0x45, 0x5f, 0x62, 0x63, 0x0a, 0x53, 0xc9, 0x01,
    0x04, 0x2a, 0x2f, 0x87, 0x86, 0x61, 0xff, 0x78,
};
#else
constexpr std::array<uint8_t, 16> BUILD_ID = {
    0x85, 0x26, 0x5c, 0x8b, 0xa4, 0x5b, 0x0b, 0x97,
    0x9b, 0x90, 0xf7, 0xa0, 0xc4, 0x5c, 0x58, 0x0b,
};
#endif

struct UnlockGetter {
    uintptr_t vtable;
    uintptr_t method;
};

#if CANDY_CRUSH_SODA
constexpr std::array<UnlockGetter, 1> UNLOCK_GETTERS = {{
    {0x4f07c60, 0x2d7bc3c},
}};
#else
constexpr std::array<UnlockGetter, 13> UNLOCK_GETTERS = {{
    {0x4ccf5e8, 0x21d1c94},
    {0x4ccf668, 0x21d1fd4},
    {0x4ccf6e8, 0x21d231c},
    {0x4ccf768, 0x21d265c},
    {0x4ccf7e8, 0x21d299c},
    {0x4ccf868, 0x21d2ce4},
    {0x4ccf8e8, 0x21d3024},
    {0x4ccf968, 0x21d336c},
    {0x4ccf9e8, 0x21d36b4},
    {0x4ccfa68, 0x21d39f4},
    {0x4ccfae8, 0x21d3cb0},
    {0x4ccfb80, 0x21d3cb0},
    {0x4ccfc00, 0x21d3ff0},
}};
#endif

bool unlocked(const void *, const void *) {
    return true;
}

bool segmentsMatch(uintptr_t base) {
    struct Check {
        uintptr_t base;
        bool matches;
    } check = {base, false};
    dl_iterate_phdr([](dl_phdr_info *info, size_t, void *data) {
        auto &check = *static_cast<Check *>(data);
        if (info->dlpi_addr != check.base) return 0;
#if CANDY_CRUSH_SODA
        constexpr std::array<uintptr_t, 3> addresses = {0, 0x4dda4c0, 0x50d2490};
        constexpr std::array<uintptr_t, 3> sizes = {0x4dd64c0, 0x2f4b40, 0x1eff00};
#else
        constexpr std::array<uintptr_t, 3> addresses = {0, 0x4c80000, 0x500b920};
        constexpr std::array<uintptr_t, 3> sizes = {0x4c7d930, 0x388000, 0x1adc98};
#endif
        constexpr std::array<uint32_t, 3> flags = {PF_R | PF_X, PF_R | PF_W, PF_R | PF_W};
        size_t count = 0;
        for (size_t index = 0; index < info->dlpi_phnum; index++) {
            const auto &header = info->dlpi_phdr[index];
            if (header.p_type != PT_LOAD) continue;
            if (count >= addresses.size() || header.p_vaddr != addresses[count]
                    || header.p_memsz != sizes[count] || header.p_flags != flags[count]) return 1;
            count++;
        }
        check.matches = count == addresses.size();
        return 1;
    }, &check);
    return check.matches;
}

int moveLimit(void *state) {
    const uintptr_t caller = reinterpret_cast<uintptr_t>(__builtin_return_address(0));
    const uintptr_t base = activeBase.load();
    const int limit = reinterpret_cast<int (*)(void *)>(base + MOVE_LIMIT_GETTER)(state);
    if (caller == base + TRACKER_MOVE_LIMIT_RETURN && limit > 0
            && limit <= std::numeric_limits<int>::max() - EXTRA_MOVES) {
        reinterpret_cast<void (*)(void *, int)>(base + MOVE_LIMIT_SETTER)(state, limit + EXTRA_MOVES);
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG, "Extra moves added, amount=%d", EXTRA_MOVES);
    }
    return limit;
}

constexpr uintptr_t CLOCK_GETTIME_GOT = 0x5004380;
constexpr double SPEED_FACTOR = 1.5;

struct TimeSpec {
    long sec;
    long nsec;
};

using ClockGettimeFn = int (*)(int, TimeSpec *);
ClockGettimeFn realClockGettime = nullptr;
int speedClockState = 0;
long speedRealSec = 0;
long speedRealNsec = 0;
long speedVirtSec = 0;
long speedVirtNsec = 0;

int hookedClockGettime(int clockId, TimeSpec *tp) {
    if (clockId != 1 && clockId != 4) return realClockGettime(clockId, tp);
    TimeSpec now{};
    const int result = realClockGettime(clockId, &now);
    if (result != 0) return result;
    if (speedClockState != 2) {
        if (speedClockState == 0) {
            speedClockState = 1;
            speedRealSec = now.sec;
            speedRealNsec = now.nsec;
            speedVirtSec = now.sec;
            speedVirtNsec = now.nsec;
            speedClockState = 2;
        } else {
            *tp = now;
            return 0;
        }
    }
    const double elapsed = static_cast<double>(now.sec - speedRealSec)
            + static_cast<double>(now.nsec - speedRealNsec) / 1000000000.0;
    const double scaled = elapsed * SPEED_FACTOR;
    const long whole = static_cast<long>(scaled);
    long sec = speedVirtSec + whole;
    long nsec = speedVirtNsec
            + static_cast<long>((scaled - static_cast<double>(whole)) * 1000000000.0);
    if (nsec >= 1000000000L) {
        sec += 1;
        nsec -= 1000000000L;
    }
    tp->sec = sec;
    tp->nsec = nsec;
    return 0;
}

Redirects redirects;

bool findGameLibrary(uintptr_t &base, const char *&path) {
    struct Search {
        const char *name;
        uintptr_t base;
        const char *path;
    } search = {GAME_LIBRARY, 0, nullptr};
    dl_iterate_phdr([](dl_phdr_info *info, size_t, void *data) {
        auto &search = *static_cast<Search *>(data);
        if (info->dlpi_name != nullptr && info->dlpi_name[0] != '\0'
                && std::strstr(info->dlpi_name, search.name) != nullptr) {
            search.base = info->dlpi_addr;
            search.path = info->dlpi_name;
            return 1;
        }
        return 0;
    }, &search);
    base = search.base;
    path = search.path;
    return base != 0;
}

// --- tap-to-pass & auto-pass implementation ---------------------------------
constexpr uintptr_t GLUC_ENTRY = 0x205c320;
constexpr uintptr_t POPUP_OPEN = 0x2ede534;
constexpr uintptr_t WIN_HANDLER_ENTRY = 0x312e734;
constexpr uintptr_t GUID_FROM_ORDINAL_OFFSET = 0x1ecced0;
constexpr uintptr_t SET_SCORE_OFFSET = 0x1f1d83c;
constexpr uintptr_t SET_STATE_OFFSET = 0x1f1d844;
constexpr uintptr_t CSAVEDATA_SAVE_OFFSET = 0x205ecb8;
constexpr uintptr_t TRAMP_WORD = 0xd61f020058000050ULL;

constexpr uint32_t TAP_PASS_SCORE = 1000;
constexpr uint32_t TAP_PASS_STATE = 4;
constexpr int32_t DEFAULT_AUTO_BATCH = 2000;

uintptr_t hookBase = 0;
bool autoPassEnabled = false;
int32_t autoBatchLimit = DEFAULT_AUTO_BATCH;
extern "C" uintptr_t glucResume = 0;
extern "C" uintptr_t openResume = 0;
extern "C" uintptr_t winResume = 0;
extern "C" uintptr_t glucTarget = 0;

void *savedStorage = nullptr;
void *savedLevels = nullptr;
void *savedWrapper = nullptr;

extern "C" void hookLog(int, const uintptr_t *frame) {
    if (savedStorage == nullptr && frame[0] != 0) {
        savedStorage = reinterpret_cast<void *>(frame[0]);
        savedLevels = reinterpret_cast<void *>(frame[1]);
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG,
                "tap-pass: storage=%p levels=%p", savedStorage, savedLevels);
    }
}

extern "C" void winHook(const uintptr_t *frame) {
    if (savedWrapper != nullptr || frame[0] == 0) return;
    const auto *mgr = reinterpret_cast<const uint8_t *>(frame[0]);
    uintptr_t wrapper = 0;
    std::memcpy(&wrapper, mgr + 984, sizeof(wrapper));
    if (wrapper != 0) {
        savedWrapper = reinterpret_cast<void *>(wrapper);
        uintptr_t w24 = 0, w32 = 0, w48 = 0, w80 = 0;
        std::memcpy(&w24, reinterpret_cast<const uint8_t *>(wrapper) + 24, sizeof(w24));
        std::memcpy(&w32, reinterpret_cast<const uint8_t *>(wrapper) + 32, sizeof(w32));
        std::memcpy(&w48, reinterpret_cast<const uint8_t *>(wrapper) + 48, sizeof(w48));
        std::memcpy(&w80, reinterpret_cast<const uint8_t *>(wrapper) + 80, sizeof(w80));
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG,
                "tap-pass: wrapper=%p w24=%p w32=%p w48=%p w80=%p",
                savedWrapper, reinterpret_cast<void *>(w24), reinterpret_cast<void *>(w32),
                reinterpret_cast<void *>(w48), reinterpret_cast<void *>(w80));
    }
}

extern "C" __attribute__((naked)) void stubGluc() {
    __asm__ volatile(
            "sub sp, sp, #144\n"
            "stp x0, x1, [sp, #0]\n"
            "stp x2, x3, [sp, #16]\n"
            "stp x4, x5, [sp, #32]\n"
            "stp x6, x7, [sp, #48]\n"
            "str x8, [sp, #64]\n"
            "str x30, [sp, #72]\n"
            "mov x0, #1\n"
            "mov x1, sp\n"
            "bl hookLog\n"
            "ldp x0, x1, [sp, #0]\n"
            "ldp x2, x3, [sp, #16]\n"
            "ldp x4, x5, [sp, #32]\n"
            "ldp x6, x7, [sp, #48]\n"
            "ldr x8, [sp, #64]\n"
            "ldr x30, [sp, #72]\n"
            "add sp, sp, #144\n"
            "sub sp, sp, #0x50\n"
            "stp x30, x21, [sp, #48]\n"
            "stp x20, x19, [sp, #64]\n"
            "mrs x21, tpidr_el0\n"
            "adrp x16, glucResume\n"
            "add x16, x16, :lo12:glucResume\n"
            "ldr x16, [x16]\n"
            "br x16\n");
}

// Replays exact prologue of 0x312e734 (read from binary bytes at activation)
extern "C" __attribute__((naked)) void stubWin() {
    __asm__ volatile(
            "sub sp, sp, #144\n"
            "stp x0, x1, [sp, #0]\n"
            "stp x2, x3, [sp, #16]\n"
            "stp x4, x5, [sp, #32]\n"
            "stp x6, x7, [sp, #48]\n"
            "str x8, [sp, #64]\n"
            "str x30, [sp, #72]\n"
            "mov x0, sp\n"
            "bl winHook\n"
            "ldp x0, x1, [sp, #0]\n"
            "ldp x2, x3, [sp, #16]\n"
            "ldp x4, x5, [sp, #32]\n"
            "ldp x6, x7, [sp, #48]\n"
            "ldr x8, [sp, #64]\n"
            "ldr x30, [sp, #72]\n"
            "add sp, sp, #144\n"
            "sub sp, sp, #0xa0\n"
            "str x30, [sp, #80]\n"
            "stp x26, x25, [sp, #96]\n"
            "stp x24, x23, [sp, #112]\n"
            "adrp x16, winResume\n"
            "add x16, x16, :lo12:winResume\n"
            "ldr x16, [x16]\n"
            "br x16\n");
}

extern "C" __attribute__((naked)) void callGluc(void *, void *, int, void *) {
    __asm__ volatile(
            "mov x8, x3\n"
            "adrp x16, glucTarget\n"
            "add x16, x16, :lo12:glucTarget\n"
            "ldr x16, [x16]\n"
            "br x16\n");
}

template <typename Fn>
Fn vtableSlot(void *obj, size_t byteOffset) {
    uintptr_t vtable = 0;
    std::memcpy(&vtable, obj, sizeof(vtable));
    uintptr_t fn = 0;
    std::memcpy(&fn, reinterpret_cast<const uint8_t *>(vtable) + byteOffset, sizeof(fn));
    return reinterpret_cast<Fn>(fn);
}

bool passSingleOrdinal(const void *guid) {
    using AccessorFn = void *(*)(void *, const void *);
    void *rec = nullptr;
    if (savedWrapper != nullptr) {
        rec = vtableSlot<AccessorFn>(savedWrapper, 56)(savedWrapper, guid);
    } else {
        rec = vtableSlot<AccessorFn>(savedStorage, 24)(savedStorage, guid);
    }
    if (rec == nullptr) return false;

    uint32_t prev[2] = {0, 0};
    std::memcpy(prev, rec, sizeof(prev));
    if (prev[0] != 0 || prev[1] != 0) return false;

    using SetWordFn = void (*)(void *, uint32_t);
    reinterpret_cast<SetWordFn>(hookBase + SET_SCORE_OFFSET)(rec, TAP_PASS_SCORE);
    reinterpret_cast<SetWordFn>(hookBase + SET_STATE_OFFSET)(rec, TAP_PASS_STATE);

    using MarkDoneFn = void (*)(void *, const void *, int);
    if (savedWrapper != nullptr) {
        vtableSlot<MarkDoneFn>(savedWrapper, 80)(savedWrapper, guid, 1);
    } else {
        void *w48 = static_cast<uint8_t *>(savedStorage) + 0x30;
        vtableSlot<MarkDoneFn>(w48, 32)(w48, guid, 1);
    }
    return true;
}

extern "C" void openHook(const uintptr_t *frame) {
    const auto *guid = reinterpret_cast<const uint8_t *>(frame[1]);
    if (guid == nullptr || savedStorage == nullptr || savedLevels == nullptr) return;

    uint32_t tapOrd = 0;
    std::memcpy(&tapOrd, guid + 20, sizeof(tapOrd));
    const uint8_t flag = guid[24];
    if (flag != 1 || tapOrd >= 0x8000) return;

    alignas(16) uint8_t curBuf[32] = {};
    callGluc(savedStorage, savedLevels, 1, curBuf);
    uint32_t glucOrd = 0;
    std::memcpy(&glucOrd, curBuf + 20, sizeof(glucOrd));

    if (tapOrd != glucOrd + 1) {
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG,
                "tap-pass: skip ord=%u (gluc=%u)", tapOrd, glucOrd);
        return;
    }

    if (!passSingleOrdinal(guid)) {
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG,
                "tap-pass: skip ord=%u (not {0, 0})", tapOrd);
        return;
    }

    uint32_t passedCount = 1;
    uint32_t lastPassedOrd = tapOrd;

    if (autoPassEnabled) {
        using GuidFromOrdinalFn = void (*)(void *, uint32_t);
        const auto guidFromOrdinal =
                reinterpret_cast<GuidFromOrdinalFn>(hookBase + GUID_FROM_ORDINAL_OFFSET);
        alignas(16) uint8_t nextGuidBuf[32] = {};
        for (uint32_t nextOrd = tapOrd + 1;
                nextOrd < 0x8000 && passedCount < static_cast<uint32_t>(autoBatchLimit);
                ++nextOrd) {
            std::memset(nextGuidBuf, 0, sizeof(nextGuidBuf));
            guidFromOrdinal(nextGuidBuf, nextOrd);
            if (!passSingleOrdinal(nextGuidBuf)) break;
            ++passedCount;
            lastPassedOrd = nextOrd;
        }
    }

    using VoidFn = void (*)(void *);
    if (savedWrapper != nullptr) {
        vtableSlot<VoidFn>(savedWrapper, 88)(savedWrapper);
    }
    void *primary = static_cast<uint8_t *>(savedStorage) - 16;
    reinterpret_cast<VoidFn>(hookBase + CSAVEDATA_SAVE_OFFSET)(primary);

    if (autoPassEnabled) {
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG,
                "auto-pass: passed=%u frontier=%u", passedCount, lastPassedOrd);
    } else {
        using AccessorFn = void *(*)(void *, const void *);
        void *rec = savedWrapper != nullptr
                ? vtableSlot<AccessorFn>(savedWrapper, 56)(savedWrapper, guid)
                : vtableSlot<AccessorFn>(savedStorage, 24)(savedStorage, guid);
        uint32_t after[2] = {0, 0};
        if (rec != nullptr) std::memcpy(after, rec, sizeof(after));
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG,
                "tap-pass: passed ord=%u gluc=%u rec={%u, %u} wrapper=%p",
                tapOrd, glucOrd, after[0], after[1], savedWrapper);
    }
}

// Fixed opener trampoline bytes — preserved verbatim
extern "C" __attribute__((naked)) void stubOpen() {
    __asm__ volatile(
            "sub sp, sp, #144\n"
            "stp x0, x1, [sp, #0]\n"
            "stp x2, x3, [sp, #16]\n"
            "stp x4, x5, [sp, #32]\n"
            "stp x6, x7, [sp, #48]\n"
            "str x8, [sp, #64]\n"
            "str x30, [sp, #72]\n"
            "mov x0, sp\n"
            "bl openHook\n"
            "ldp x0, x1, [sp, #0]\n"
            "ldp x2, x3, [sp, #16]\n"
            "ldp x4, x5, [sp, #32]\n"
            "ldp x6, x7, [sp, #48]\n"
            "ldr x8, [sp, #64]\n"
            "ldr x30, [sp, #72]\n"
            "add sp, sp, #144\n"
            "sub sp, sp, #0x90\n"
            "stp x30, x25, [sp, #80]\n"
            "stp x24, x23, [sp, #96]\n"
            "stp x22, x21, [sp, #112]\n"
            "adrp x16, openResume\n"
            "add x16, x16, :lo12:openResume\n"
            "ldr x16, [x16]\n"
            "br x16\n");
}

jint activate(jint features, jint batchSize) {
    autoBatchLimit = batchSize < 0 ? 0 : batchSize;
    if (redirects.pending) return redirects.recover();
    if (features == 0 || (features & ~(UNLOCK_SLOTS | ADD_MOVES | UNLOCK_LEVELS | SPEED_UP | TAP_PASS | AUTO_PASS)) != 0) {
        __android_log_print(ANDROID_LOG_WARN, LOG_TAG, "diag: rejected features=%d", features);
        return -1;
    }
#if CANDY_CRUSH_SODA
    if ((features & UNLOCK_LEVELS) != 0) return -1;
#endif
    uintptr_t base = 0;
    const char *libraryPath = nullptr;
    if (!findGameLibrary(base, libraryPath)) {
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG, "diag: game library not loaded yet");
        return 0;
    }
    struct stat file = {};
    if (libraryPath != nullptr && stat(libraryPath, &file) == 0
            && file.st_size != GAME_LIBRARY_SIZE) {
        __android_log_print(ANDROID_LOG_WARN, LOG_TAG, "diag: size mismatch path=%s size=%lld",
                libraryPath, static_cast<long long>(file.st_size));
        return -1;
    }
    __android_log_print(ANDROID_LOG_INFO, LOG_TAG, "diag: activate features=%d base=%p path=%s",
            features, reinterpret_cast<void *>(base), libraryPath != nullptr ? libraryPath : "(null)");
    if (!segmentsMatch(base)) {
        __android_log_print(ANDROID_LOG_WARN, LOG_TAG, "diag: segments mismatch");
        return -1;
    }
    if (std::memcmp(reinterpret_cast<void *>(base + BUILD_ID_OFFSET), BUILD_ID.data(), BUILD_ID.size()) != 0) {
        __android_log_print(ANDROID_LOG_WARN, LOG_TAG, "diag: build id mismatch");
        return -1;
    }
    redirects = {};
    auto &changes = redirects.changes;
    auto &changeCount = redirects.changeCount;
    if ((features & UNLOCK_SLOTS) != 0) {
        for (const auto &getter : UNLOCK_GETTERS) {
            changes[changeCount++] = {base + getter.vtable + UNLOCK_SLOT,
                    base + getter.method, reinterpret_cast<uintptr_t>(&unlocked)};
        }
    }
    if ((features & ADD_MOVES) != 0) {
#if CANDY_CRUSH_SODA
        constexpr uintptr_t INITIALIZE_MOVES_OFFSET = 0x32a8d28;
        constexpr uintptr_t ADJUST_MOVES_OFFSET = 0x7889b0;
        constexpr uintptr_t STORE_MOVES_OFFSET = 0x1a95334;
        constexpr uintptr_t DISPLAY_MOVES_OFFSET = 0x27c04a0;
        constexpr uintptr_t ADJUST_DISPLAY_OFFSET = 0x4dcde74;
        constexpr uintptr_t FINISH_DISPLAY_OFFSET = 0x4dcdeb4;
        constexpr uint32_t CALL_ADJUST_DISPLAY = 0x94983675;
        constexpr std::array<uint32_t, 3> ADJUST_DISPLAY_CODE = {0x31001433, 0x1a936033, 0x1400000e};
        constexpr std::array<uint32_t, 3> FINISH_DISPLAY_CODE = {0x7100003f, 0x1a81c273, 0xd65f03c0};
        constexpr uint32_t BRANCH_TO_ADJUST_MOVES = 0x17537f22;
        constexpr std::array<uint32_t, 4> ADJUST_MOVES_CODE = {0x31001428, 0x1a886028, 0x7100003f, 0x144c325e};
        constexpr std::array<uint32_t, 3> STORE_MOVES_CODE = {0x1a81c101, 0x29000401, 0x14604e7c};
        if (*reinterpret_cast<uint32_t *>(base + DISPLAY_MOVES_OFFSET) != CALL_ADJUST_DISPLAY
                || std::memcmp(reinterpret_cast<void *>(base + ADJUST_DISPLAY_OFFSET),
                        ADJUST_DISPLAY_CODE.data(), sizeof(ADJUST_DISPLAY_CODE)) != 0
                || std::memcmp(reinterpret_cast<void *>(base + FINISH_DISPLAY_OFFSET),
                        FINISH_DISPLAY_CODE.data(), sizeof(FINISH_DISPLAY_CODE)) != 0
                || *reinterpret_cast<uint32_t *>(base + INITIALIZE_MOVES_OFFSET) != BRANCH_TO_ADJUST_MOVES
                || std::memcmp(reinterpret_cast<void *>(base + ADJUST_MOVES_OFFSET),
                        ADJUST_MOVES_CODE.data(), sizeof(ADJUST_MOVES_CODE)) != 0
                || std::memcmp(reinterpret_cast<void *>(base + STORE_MOVES_OFFSET),
                        STORE_MOVES_CODE.data(), sizeof(STORE_MOVES_CODE)) != 0) return -1;
#else
        if (*reinterpret_cast<uintptr_t *>(base + MOVE_LIMIT_SLOT + sizeof(uintptr_t))
                != base + MOVE_LIMIT_SETTER) {
            __android_log_print(ANDROID_LOG_WARN, LOG_TAG, "diag: move limit slot mismatch");
            return -1;
        }
        changes[changeCount++] = {base + MOVE_LIMIT_SLOT, base + MOVE_LIMIT_GETTER,
                reinterpret_cast<uintptr_t>(&moveLimit)};
#endif
    }
#if !CANDY_CRUSH_SODA
    if ((features & UNLOCK_LEVELS) != 0) {
        constexpr uintptr_t IS_LEVEL_UNLOCKED_OFFSET = 0x205c0bc;
        constexpr uint64_t IS_LEVEL_UNLOCKED_ORIGINAL = 0xf9001bfed10183ffULL;
        constexpr uint64_t RETURN_TRUE = 0xd65f03c052800020ULL;
        changes[changeCount++] = {base + IS_LEVEL_UNLOCKED_OFFSET,
                IS_LEVEL_UNLOCKED_ORIGINAL, RETURN_TRUE};
    }
#endif
    if ((features & SPEED_UP) != 0) {
        const auto real = reinterpret_cast<uintptr_t>(dlsym(RTLD_DEFAULT, "clock_gettime"));
        if (real == 0) {
            __android_log_print(ANDROID_LOG_WARN, LOG_TAG, "diag: clock_gettime not found");
            return -1;
        }
        realClockGettime = reinterpret_cast<ClockGettimeFn>(real);
        const uintptr_t gotSlot = base + CLOCK_GETTIME_GOT;
        const uintptr_t currentGot = readSlot(gotSlot);
        if (currentGot != real && (currentGot < base || currentGot >= base + 0x4c7d930)) {
            __android_log_print(ANDROID_LOG_WARN, LOG_TAG, "diag: clock got unexpected value=%p",
                    reinterpret_cast<void *>(currentGot));
            return -1;
        }
        changes[changeCount++] = {gotSlot, currentGot,
                reinterpret_cast<uintptr_t>(&hookedClockGettime)};
    }
    if ((features & (TAP_PASS | AUTO_PASS)) != 0) {
        hookBase = base;
        autoPassEnabled = (features & AUTO_PASS) != 0;
        glucResume = base + GLUC_ENTRY + 16;
        glucTarget = base + GLUC_ENTRY;
        openResume = base + POPUP_OPEN + 16;
        winResume = base + WIN_HANDLER_ENTRY + 16;

        changes[changeCount++] = {base + GLUC_ENTRY, 0xa90357fed10143ffULL, TRAMP_WORD};
        changes[changeCount++] = {base + GLUC_ENTRY + 8, 0xd53bd055a9044ff4ULL,
                reinterpret_cast<uintptr_t>(&stubGluc)};

        changes[changeCount++] = {base + POPUP_OPEN, 0xa90567fed10243ffULL, TRAMP_WORD};
        changes[changeCount++] = {base + POPUP_OPEN + 8, 0xa90757f6a9065ff8ULL,
                reinterpret_cast<uintptr_t>(&stubOpen)};

        // Read-only wrapper capture hook at 0x312e734 (validates exact prologue words)
        uint64_t winWord0 = 0, winWord1 = 0;
        std::memcpy(&winWord0, reinterpret_cast<const void *>(base + WIN_HANDLER_ENTRY), sizeof(winWord0));
        std::memcpy(&winWord1, reinterpret_cast<const void *>(base + WIN_HANDLER_ENTRY + 8), sizeof(winWord1));
        if (winWord0 == 0xf9002bfed10283ffULL && winWord1 == 0xa9075ff8a90667faULL) {
            changes[changeCount++] = {base + WIN_HANDLER_ENTRY, winWord0, TRAMP_WORD};
            changes[changeCount++] = {base + WIN_HANDLER_ENTRY + 8, winWord1,
                    reinterpret_cast<uintptr_t>(&stubWin)};
        } else {
            __android_log_print(ANDROID_LOG_INFO, LOG_TAG,
                    "tap-pass: win prologue words=0x%llx 0x%llx (using fallback w48)",
                    static_cast<unsigned long long>(winWord0),
                    static_cast<unsigned long long>(winWord1));
        }
    }
    const long pageSize = getpagesize();
    if (pageSize <= 0) return -1;
    const auto pageMask = static_cast<uintptr_t>(pageSize) - 1;
    redirects.pageSize = static_cast<size_t>(pageSize);
    auto &pages = redirects.pages;
    auto &pageCount = redirects.pageCount;
    for (size_t index = 0; index < changeCount; index++) {
        auto &change = changes[index];
        const uintptr_t current = readSlot(change.slot);
        if (current != change.expected && current != change.replacement) {
            __android_log_print(ANDROID_LOG_WARN, LOG_TAG,
                    "diag: change %zu value mismatch slot=%p current=%p expected=%p",
                    index, reinterpret_cast<void *>(change.slot),
                    reinterpret_cast<void *>(current), reinterpret_cast<void *>(change.expected));
            return -1;
        }
        change.original = current;
        const uintptr_t page = change.slot & ~pageMask;
        bool found = false;
        for (size_t existing = 0; existing < pageCount; existing++) {
            if (pages[existing].address == page) found = true;
        }
        if (!found) {
            __android_log_print(ANDROID_LOG_INFO, LOG_TAG,
                    "diag: new page %zu offset=0x%zx pageSize=%ld",
                    pageCount + 1, static_cast<size_t>(page - base), pageSize);
            if (pageCount == pages.size()) {
                __android_log_print(ANDROID_LOG_WARN, LOG_TAG, "diag: too many pages");
                return -1;
            }
            const int protection = protectionAt(page, pageSize);
            if (protection < 0 || (protection & PROT_READ) == 0) {
                __android_log_print(ANDROID_LOG_WARN, LOG_TAG,
                        "diag: protection lookup failed page=%p protection=%d",
                        reinterpret_cast<void *>(page), protection);
                return -1;
            }
            pages[pageCount++] = {page, protection};
        }
    }
    activeBase.store(base);
    const int result = redirects.install();
    if (result != 1) return result;
    if ((features & UNLOCK_SLOTS) != 0) {
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG, "Booster slots unlocked, count=%zu", UNLOCK_GETTERS.size());
    }
    if ((features & ADD_MOVES) != 0) {
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG, "Extra moves enabled, amount=%d", EXTRA_MOVES);
    }
    if ((features & UNLOCK_LEVELS) != 0) {
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG, "All levels unlocked");
    }
    if ((features & SPEED_UP) != 0) {
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG, "Game speed enabled, factor=1.5");
    }
    if ((features & TAP_PASS) != 0) {
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG, "Tap-to-pass enabled");
    }
    if ((features & AUTO_PASS) != 0) {
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG, "Auto tap-pass bot enabled, batch=%d", autoBatchLimit);
    }
    return 1;
}

}

extern "C" JNIEXPORT jint JNICALL
Java_app_hxreborn_extension_candycrushsaga_GameModifiers_activate(JNIEnv *, jclass, jint features, jint batchSize) {
    return activate(features, batchSize);
}
