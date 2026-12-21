package com.akshaykadam.pixelboard.extension.clipboard;

/**
 * Keeps clipboard cards clean: only the clip content, no timer or ordering
 * number lines.
 *
 * <p>Earlier GboardWu-based builds decorated card text at display time with
 * metadata lines like {@code [1]} (order) and {@code [45m33s primary]}
 * (expiry countdown), both default-on. That runtime is not part of this
 * bundle, but a device that previously ran it can still surface the prefix
 * (patched-over APK or decorated stored text), so the exact Wu metadata
 * pattern is stripped here before the card preview is bound. A clip that
 * merely starts with a single {@code [1]} line is left untouched: stripping
 * requires the order line to be followed by a countdown/special/creation
 * line, matching Wu's stacked format.</p>
 */
public final class GboardClipboardPreviewTextRuntime {
    private GboardClipboardPreviewTextRuntime() {
    }

    public static String cleanPreview(String text) {
        if (text == null || text.length() < 4 || text.charAt(0) != '[') {
            return text;
        }
        int firstEnd = text.indexOf('\n');
        if (firstEnd < 0 || !isBracketedOrder(text.substring(0, firstEnd))) {
            return text;
        }
        int secondStart = firstEnd + 1;
        int secondEnd = text.indexOf('\n', secondStart);
        String secondLine = secondEnd < 0
                ? text.substring(secondStart)
                : text.substring(secondStart, secondEnd);
        if (!isBracketedMetadata(secondLine)) {
            return text;
        }
        int restStart = secondEnd < 0 ? text.length() : secondEnd + 1;
        // Optional third line: creation time, e.g. [21/12 22:02].
        if (restStart < text.length()) {
            int thirdEnd = text.indexOf('\n', restStart);
            String thirdLine = thirdEnd < 0
                    ? text.substring(restStart)
                    : text.substring(restStart, thirdEnd);
            if (isBracketedCreationTime(thirdLine)) {
                restStart = thirdEnd < 0 ? text.length() : thirdEnd + 1;
            }
        }
        return text.substring(restStart);
    }

    private static boolean isBracketedOrder(String line) {
        String token = bracketToken(line);
        if (token == null || token.isEmpty()) {
            return false;
        }
        for (int i = 0; i < token.length(); i++) {
            if (!Character.isDigit(token.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean isBracketedMetadata(String line) {
        String token = bracketToken(line);
        if (token == null) {
            return false;
        }
        if (token.endsWith(" primary")) {
            token = token.substring(0, token.length() - " primary".length());
        }
        return "pinned".equals(token)
                || "special".equals(token)
                || "inf".equals(token)
                || isCountdown(token)
                || isCreationTime(token);
    }

    private static boolean isBracketedCreationTime(String line) {
        String token = bracketToken(line);
        return token != null && isCreationTime(token);
    }

    private static String bracketToken(String line) {
        if (line == null || line.length() < 3
                || line.charAt(0) != '[' || line.charAt(line.length() - 1) != ']') {
            return null;
        }
        return line.substring(1, line.length() - 1);
    }

    /** Countdown tokens: 45s, 45m33s, 1h2m3s. */
    private static boolean isCountdown(String token) {
        return token.matches("(?:\\d+h\\d+m|\\d+m)?\\d+s");
    }

    /** Creation-time tokens: 21/12 22:02. */
    private static boolean isCreationTime(String token) {
        return token.matches("\\d{1,2}/\\d{1,2} \\d{2}:\\d{2}");
    }
}
