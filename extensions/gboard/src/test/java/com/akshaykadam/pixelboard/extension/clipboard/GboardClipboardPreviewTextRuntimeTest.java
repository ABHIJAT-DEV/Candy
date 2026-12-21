package com.akshaykadam.pixelboard.extension.clipboard;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class GboardClipboardPreviewTextRuntimeTest {
    @Test
    public void stripsOrderAndCountdownPrefix() {
        assertEquals("hello", GboardClipboardPreviewTextRuntime.cleanPreview(
                "[1]\n[45m33s primary]\nhello"));
        assertEquals("world", GboardClipboardPreviewTextRuntime.cleanPreview(
                "[2]\n[45m27s]\nworld"));
    }

    @Test
    public void stripsSpecialTipPrefix() {
        assertEquals("tip", GboardClipboardPreviewTextRuntime.cleanPreview(
                "[3]\n[special]\ntip"));
    }

    @Test
    public void stripsOptionalCreationTimeLine() {
        assertEquals("hello", GboardClipboardPreviewTextRuntime.cleanPreview(
                "[1]\n[1h2m3s]\n[21/12 22:02]\nhello"));
    }

    @Test
    public void keepsLegitBracketedFirstLine() {
        assertEquals("[1]\nhello", GboardClipboardPreviewTextRuntime.cleanPreview(
                "[1]\nhello"));
        assertEquals("[todo]\nhello", GboardClipboardPreviewTextRuntime.cleanPreview(
                "[todo]\nhello"));
    }

    @Test
    public void keepsCleanText() {
        assertEquals("hello", GboardClipboardPreviewTextRuntime.cleanPreview("hello"));
        assertNull(GboardClipboardPreviewTextRuntime.cleanPreview(null));
    }
}
