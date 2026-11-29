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
#include <memory>
#include <limits>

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

// Game speed: the engine reads its frame clock through clock_gettime's GOT
// entry. Redirecting that entry to a wrapper running a compressed timeline
// (real time * SPEED_FACTOR) makes every animation, effect and transition
// the engine derives from that clock run faster. Wall-clock time
// (CLOCK_REALTIME) is never scaled, so lives and event timers stay honest.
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
    // 1 = CLOCK_MONOTONIC, 4 = CLOCK_MONOTONIC_RAW (same values on Android
    // and glibc). Everything else passes through untouched.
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

// Finds the loaded game library's base address and file path by walking the
// program headers. This used to dlsym a JNI method of the game library and
// dladdr it, but that symbol is not exported by this game build (the native
// methods are registered dynamically), so the lookup always failed and
// activation was rejected before anything was installed.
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

// --- diagnostic hooks -------------------------------------------------------
// Trampoline hooks on the two ProgressUtil frontier functions (to learn the
// storage/levels objects and the guid layout at runtime) and a vtable
// redirect on the pre-level popup opener (the level-tap entry point).
constexpr uintptr_t GLUC_ENTRY = 0x205c320;
constexpr uintptr_t GLUU_ENTRY = 0x205c740;
constexpr uintptr_t POPUP_OPEN_SLOT = 0x4def718;
constexpr uintptr_t POPUP_OPEN = 0x2ede534;
constexpr uintptr_t SET_LATEST_SHOWN = 0x2064578;
constexpr uintptr_t TRAMP_WORD = 0xd61f020058000050ULL;

uintptr_t hookBase = 0;
extern "C" uintptr_t glucResume = 0;
extern "C" uintptr_t gluuResume = 0;
extern "C" uintptr_t openResume = 0;
void *savedStorage = nullptr;
void *savedLevels = nullptr;

extern "C" void hookLog(int, const uintptr_t *frame) {
    if (savedStorage == nullptr && frame[0] != 0) {
        savedStorage = reinterpret_cast<void *>(frame[0]);
        savedLevels = reinterpret_cast<void *>(frame[1]);
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG, "hook: context captured");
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

extern "C" __attribute__((naked)) void stubGluu() {
    __asm__ volatile(
            "sub sp, sp, #144\n"
            "stp x0, x1, [sp, #0]\n"
            "stp x2, x3, [sp, #16]\n"
            "stp x4, x5, [sp, #32]\n"
            "stp x6, x7, [sp, #48]\n"
            "str x8, [sp, #64]\n"
            "str x30, [sp, #72]\n"
            "mov x0, #2\n"
            "mov x1, sp\n"
            "bl hookLog\n"
            "ldp x0, x1, [sp, #0]\n"
            "ldp x2, x3, [sp, #16]\n"
            "ldp x4, x5, [sp, #32]\n"
            "ldp x6, x7, [sp, #48]\n"
            "ldr x8, [sp, #64]\n"
            "ldr x30, [sp, #72]\n"
            "add sp, sp, #144\n"
            "sub sp, sp, #0x1e0\n"
            "mrs x24, tpidr_el0\n"
            "mov x19, x8\n"
            "mov w20, w2\n"
            "adrp x16, gluuResume\n"
            "add x16, x16, :lo12:gluuResume\n"
            "ldr x16, [x16]\n"
            "br x16\n");
}

extern "C" uintptr_t glucTarget = 0;

// GLUC returns the guid by sret: the output buffer must be passed in x8,
// not in x3 like an ordinary fourth argument.
extern "C" __attribute__((naked)) void callGluc(void *, void *, int, void *) {
    __asm__ volatile(
            "mov x8, x3\n"
            "adrp x16, glucTarget\n"
            "add x16, x16, :lo12:glucTarget\n"
            "ldr x16, [x16]\n"
            "br x16\n");
}

// Read-only record-array dump. Layout proven statically from the constructor
// (0x205e630-0x205e79c): primary+0x5E0 = base ptr (== primary+0x5F8),
// primary+0x5EC = count (0x8000), 8-byte records indexed by level ordinal.
// A record is "done" when its word at +4 is >= 1 (0x1f1d84c).
// primary = captured ILevelStorage subobject - 16. No writes anywhere.
bool recArray(const uint8_t *primary, const uint8_t **base) {
    uintptr_t b = 0;
    int32_t n = 0;
    std::memcpy(&b, primary + 0x5E0, sizeof b);
    std::memcpy(&n, primary + 0x5EC, sizeof n);
    if (b != reinterpret_cast<uintptr_t>(primary + 0x5F8) || n != 0x8000) {
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG,
                "rec: unexpected base=%p expected=%p n=%d",
                reinterpret_cast<void *>(b), static_cast<const void *>(primary + 0x5F8), n);
        return false;
    }
    *base = reinterpret_cast<const uint8_t *>(b);
    return true;
}

void dumpRecs(const uint8_t *primary, int center) {
    const uint8_t *base = nullptr;
    if (!recArray(primary, &base)) return;
    for (int o = center - 3; o <= center + 2; ++o) {
        if (o < 0 || o >= 0x8000) continue;
        uint32_t w[2];
        std::memcpy(w, base + 8 * static_cast<size_t>(o), sizeof w);
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG, "rec[%d] = {%u, %u}", o, w[0], w[1]);
    }
}

extern "C" void openHook(const uintptr_t *frame) {
    const uint8_t *guid = reinterpret_cast<const uint8_t *>(frame[1]);
    if (guid == nullptr) return;
    uint32_t tapOrd = 0;
    std::memcpy(&tapOrd, guid + 20, sizeof tapOrd);
    const uint8_t flag = guid[24];
    if (savedStorage == nullptr) {
        __android_log_print(ANDROID_LOG_INFO, LOG_TAG,
                "tap: popup ord=%u (no context yet)", tapOrd);
        return;
    }
    alignas(16) uint8_t curBuf[32] = {};
    callGluc(savedStorage, savedLevels, 1, curBuf);
    uint32_t rawOrd = 0;
    std::memcpy(&rawOrd, curBuf + 20, sizeof rawOrd);
    __android_log_print(ANDROID_LOG_INFO, LOG_TAG,
            "tap: popup ord=%u flag=%u gluc=%u", tapOrd, flag, rawOrd);
    const uint8_t *primary = static_cast<const uint8_t *>(savedStorage) - 16;
    if (flag == 1 && tapOrd < 0x8000) dumpRecs(primary, static_cast<int>(tapOrd));
}

// Caller log for the record accessors (primary 0x2063020, storage 0x206315c).
// Logs each distinct return address once, so a real win shows which new
// functions touch the record array. Read-only: nothing is modified.
constexpr uintptr_t REC_ACCESS_A = 0x2063020;
constexpr uintptr_t REC_ACCESS_B = 0x206315c;
extern "C" uintptr_t recAResume = 0;
extern "C" uintptr_t recBResume = 0;
uintptr_t recSeen[64];
int recSeenCount = 0;

extern "C" void recHook(const uintptr_t *frame, int which) {
    const uintptr_t lr = frame[9];
    const uintptr_t key = lr | static_cast<uintptr_t>(which);
    for (int i = 0; i < recSeenCount; i++) {
        if (recSeen[i] == key) return;
    }
    if (recSeenCount >= 64) return;
    recSeen[recSeenCount++] = key;
    uint32_t ord = 0;
    uint8_t flag = 0;
    const auto *guid = reinterpret_cast<const uint8_t *>(frame[1]);
    if (guid != nullptr) {
        std::memcpy(&ord, guid + 20, sizeof ord);
        flag = guid[24];
    }
    __android_log_print(ANDROID_LOG_INFO, LOG_TAG,
            "rec-caller: which=%d lr=0x%zx ord=%u flag=%u n=%d",
            which, static_cast<size_t>(lr - hookBase), ord, flag, recSeenCount);
}

extern "C" __attribute__((naked)) void stubRecA() {
    __asm__ volatile(
            "sub sp, sp, #144\n"
            "stp x0, x1, [sp, #0]\n"
            "stp x2, x3, [sp, #16]\n"
            "stp x4, x5, [sp, #32]\n"
            "stp x6, x7, [sp, #48]\n"
            "str x8, [sp, #64]\n"
            "str x30, [sp, #72]\n"
            "mov x0, sp\n"
            "mov w1, #0\n"
            "bl recHook\n"
            "ldp x0, x1, [sp, #0]\n"
            "ldp x2, x3, [sp, #16]\n"
            "ldp x4, x5, [sp, #32]\n"
            "ldp x6, x7, [sp, #48]\n"
            "ldr x8, [sp, #64]\n"
            "ldr x30, [sp, #72]\n"
            "add sp, sp, #144\n"
            "sub sp, sp, #0x70\n"
            "stp x30, x25, [sp, #48]\n"
            "stp x24, x23, [sp, #64]\n"
            "stp x22, x21, [sp, #80]\n"
            "adrp x16, recAResume\n"
            "add x16, x16, :lo12:recAResume\n"
            "ldr x16, [x16]\n"
            "br x16\n");
}

extern "C" __attribute__((naked)) void stubRecB() {
    __asm__ volatile(
            "sub sp, sp, #144\n"
            "stp x0, x1, [sp, #0]\n"
            "stp x2, x3, [sp, #16]\n"
            "stp x4, x5, [sp, #32]\n"
            "stp x6, x7, [sp, #48]\n"
            "str x8, [sp, #64]\n"
            "str x30, [sp, #72]\n"
            "mov x0, sp\n"
            "mov w1, #1\n"
            "bl recHook\n"
            "ldp x0, x1, [sp, #0]\n"
            "ldp x2, x3, [sp, #16]\n"
            "ldp x4, x5, [sp, #32]\n"
            "ldp x6, x7, [sp, #48]\n"
            "ldr x8, [sp, #64]\n"
            "ldr x30, [sp, #72]\n"
            "add sp, sp, #144\n"
            "sub sp, sp, #0x70\n"
            "stp x30, x25, [sp, #48]\n"
            "stp x24, x23, [sp, #64]\n"
            "stp x22, x21, [sp, #80]\n"
            "adrp x16, recBResume\n"
            "add x16, x16, :lo12:recBResume\n"
            "ldr x16, [x16]\n"
            "br x16\n");
}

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

jint activate(jint features) {
    if (redirects.pending) return redirects.recover();
    if (features == 0 || (features & ~(UNLOCK_SLOTS | ADD_MOVES | UNLOCK_LEVELS | SPEED_UP | TAP_PASS)) != 0) {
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
    // When the library path is a real file, enforce its size as before. A
    // path that cannot be stat'ed (for example one pointing inside the APK)
    // is not a rejection: the segment layout and build ID checks below
    // verify the binary's identity from memory either way.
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
        // ProgressUtil::IsLevelUnlocked(const CLevelGUID &, const ILevelStorage &,
        // const ILevels &). Overwriting its first two instructions with
        // "mov w0, #1; ret" makes every level on the map report unlocked.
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
    if ((features & TAP_PASS) != 0) {
        hookBase = base;
        glucResume = base + GLUC_ENTRY + 16;
        glucTarget = base + GLUC_ENTRY;
        openResume = base + POPUP_OPEN + 16;
        changes[changeCount++] = {base + GLUC_ENTRY, 0xa90357fed10143ffULL, TRAMP_WORD};
        changes[changeCount++] = {base + GLUC_ENTRY + 8, 0xd53bd055a9044ff4ULL,
                reinterpret_cast<uintptr_t>(&stubGluc)};
        changes[changeCount++] = {base + POPUP_OPEN, 0xa90567fed10243ffULL, TRAMP_WORD};
        changes[changeCount++] = {base + POPUP_OPEN + 8, 0xa90757f6a9065ff8ULL,
                reinterpret_cast<uintptr_t>(&stubOpen)};
        if (changeCount + 4 <= changes.size()) {
            recAResume = base + REC_ACCESS_A + 16;
            recBResume = base + REC_ACCESS_B + 16;
            changes[changeCount++] = {base + REC_ACCESS_A, 0xa90367fed101c3ffULL, TRAMP_WORD};
            changes[changeCount++] = {base + REC_ACCESS_A + 8, 0xa90557f6a9045ff8ULL,
                    reinterpret_cast<uintptr_t>(&stubRecA)};
            changes[changeCount++] = {base + REC_ACCESS_B, 0xa90367fed101c3ffULL, TRAMP_WORD};
            changes[changeCount++] = {base + REC_ACCESS_B + 8, 0xa90557f6a9045ff8ULL,
                    reinterpret_cast<uintptr_t>(&stubRecB)};
        } else {
            __android_log_print(ANDROID_LOG_WARN, LOG_TAG, "diag: no room for record hooks");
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
    return 1;
}

}

extern "C" JNIEXPORT jint JNICALL
Java_app_hxreborn_extension_candycrushsaga_GameModifiers_activate(JNIEnv *, jclass, jint features) {
    return activate(features);
}
