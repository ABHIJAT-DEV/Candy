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

#if !CANDY_CRUSH_SODA
// ProgressUtil::GetLatestLevelUnlockedUncapped only ever reports one level
// past the latest completed one, and that value is the map's unlock
// frontier. This replacement walks the progression's next-level chain from
// the latest completed level to the end of the content and reports the
// final level instead, so every level falls inside the frontier.
struct LevelGuid {
    std::uint32_t words[7];
};

using LatestCompletedFn = LevelGuid (*)(void *, void *, int);
using NextLevelFn = LevelGuid (*)(void *, const LevelGuid *, int);

LevelGuid latestUnlockedReplacement(void *storage, void *levels, int feature) {
    static void *cachedLevels = nullptr;
    static LevelGuid cachedGuid{};
    static bool cached = false;
    if (cached && cachedLevels == levels) return cachedGuid;
    const uintptr_t base = activeBase.load();
    LevelGuid current = reinterpret_cast<LatestCompletedFn>(base + 0x205c320)(storage, levels, feature);
    const LevelGuid completed = current;
    auto *vtable = *reinterpret_cast<void ***>(levels);
    const auto nextLevel = reinterpret_cast<NextLevelFn>(vtable[0x78 / sizeof(void *)]);
    for (int step = 0; step < 200000; step++) {
        const LevelGuid next = nextLevel(levels, &current, feature);
        if (next.words[0] == 0) break;
        current = next;
    }
    // Cache only a walk that actually advanced past the latest completed
    // level; an early call made before the progression data is ready must
    // not poison later calls with a stale frontier.
    bool advanced = false;
    for (int word = 0; word < 7; word++) {
        if (current.words[word] != completed.words[word]) advanced = true;
    }
    if (advanced) {
        cachedLevels = levels;
        cachedGuid = current;
        cached = true;
    }
    return current;
}
#endif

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

jint activate(jint features) {
    if (redirects.pending) return redirects.recover();
    if (features == 0 || (features & ~(UNLOCK_SLOTS | ADD_MOVES | UNLOCK_LEVELS)) != 0) {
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
        // GetLatestLevelUnlockedUncapped (see latestUnlockedReplacement)
        // gets an absolute jump at its entry:
        // ldr x16, [pc, #8]; br x16; .quad latestUnlockedReplacement.
        constexpr uintptr_t LATEST_UNLOCKED_OFFSET = 0x205c740;
        constexpr uint64_t LATEST_UNLOCKED_ORIGINAL_A = 0xd53bd058d10783ffULL;
        constexpr uint64_t LATEST_UNLOCKED_ORIGINAL_B = 0x2a0203f4aa0803f3ULL;
        constexpr uint64_t JUMP_TO_REPLACEMENT = 0xd61f020058000050ULL;
        changes[changeCount++] = {base + LATEST_UNLOCKED_OFFSET,
                LATEST_UNLOCKED_ORIGINAL_A, JUMP_TO_REPLACEMENT};
        changes[changeCount++] = {base + LATEST_UNLOCKED_OFFSET + sizeof(uintptr_t),
                LATEST_UNLOCKED_ORIGINAL_B,
                reinterpret_cast<uintptr_t>(&latestUnlockedReplacement)};
    }
#endif
    const long pageSize = sysconf(_SC_PAGESIZE);
    if (pageSize <= 0) return -1;
    const auto pageMask = static_cast<uintptr_t>(pageSize) - 1;
    redirects.pageSize = static_cast<size_t>(pageSize);
    auto &pages = redirects.pages;
    auto &pageCount = redirects.pageCount;
    for (size_t index = 0; index < changeCount; index++) {
        auto &change = changes[index];
        const uintptr_t current = reinterpret_cast<std::atomic<uintptr_t> *>(change.slot)->load();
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
    return 1;
}

}

extern "C" JNIEXPORT jint JNICALL
Java_app_hxreborn_extension_candycrushsaga_GameModifiers_activate(JNIEnv *, jclass, jint features) {
    return activate(features);
}
