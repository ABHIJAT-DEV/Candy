package dev.jason.gboardpatches.extension.settings.search;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.Arrays;

public final class GboardSettingsSearchMatcherTest {
    private static int title(String query, String title) {
        int total = 0;
        for (String term : GboardSettingsSearchMatcher.terms(query)) {
            int score = GboardSettingsSearchMatcher.scoreTitle(
                    term, GboardSettingsSearchMatcher.prepare(title));
            if (score == 0) {
                return 0;
            }
            total += score;
        }
        return total;
    }

    @Test
    public void foldsWidthCaseAndPunctuation() {
        assertEquals(Arrays.asList("ocr", "engine"),
                GboardSettingsSearchMatcher.terms("  ＯＣＲ　engine "));
        assertEquals("wificlipboard",
                GboardSettingsSearchMatcher.prepare("Wi-Fi Clipboard").normalized);
    }

    @Test
    public void exactPrefixAndSubstringRankInOrder() {
        int exact = title("Glassware", "Glassware");
        int prefix = title("Glass", "Glassware");
        int wordStart = title("glass", "Frosted Glass");
        int substring = title("ware", "Glassware");
        assertEquals(GboardSettingsSearchMatcher.EXACT, exact);
        assertEquals(GboardSettingsSearchMatcher.PREFIX, prefix);
        assertEquals(GboardSettingsSearchMatcher.SUBSTRING
                + GboardSettingsSearchMatcher.WORD_START_BONUS, wordStart);
        assertEquals(GboardSettingsSearchMatcher.SUBSTRING, substring);
    }

    @Test
    public void lettersInOrderMatchAcrossWordsAndWithinAWord() {
        assertTrue(title("frgl", "Frosted Glass") > GboardSettingsSearchMatcher.TYPO);
        assertTrue(title("glwr", "Glassware") > GboardSettingsSearchMatcher.TYPO);
        assertTrue(title("glwr", "Glassware") < GboardSettingsSearchMatcher.SUBSTRING);
    }

    @Test
    public void scatteredCharactersDoNotMatch() {
        assertEquals(0, title("lpk", "Long press the globe key to switch input modes"));
    }

    @Test
    public void missingLettersMatchAsLettersInOrder() {
        assertTrue(title("trasparency", "Key transparency") > GboardSettingsSearchMatcher.TYPO);
        assertTrue(title("blr", "Enable live blur keys") > GboardSettingsSearchMatcher.TYPO);
        assertEquals(0, title("bzr", "Enable live blur keys"));
    }

    @Test
    public void englishTyposMatchWholeAndPartialWords() {
        assertEquals(GboardSettingsSearchMatcher.TYPO, title("blurr", "Enable live blur"));
        assertEquals(GboardSettingsSearchMatcher.TYPO, title("trensparency", "Key transparency"));
        assertEquals(GboardSettingsSearchMatcher.TYPO, title("trens", "Key transparency"));
        assertEquals(0, title("blxyz", "Enable live blur"));
    }

    @Test
    public void singleCharacterOnlyMatchesAsSubstring() {
        assertEquals(GboardSettingsSearchMatcher.SUBSTRING, title("a", "Glassware"));
        assertEquals(0, title("z", "Frosted Glass"));
    }

    @Test
    public void everyTermHasToMatch() {
        assertTrue(title("key trans", "Key transparency") > 0);
        assertEquals(0, title("key ftp", "Key transparency"));
    }

    @Test
    public void summariesOnlyMatchSubstrings() {
        GboardSettingsSearchMatcher.Text summary =
                GboardSettingsSearchMatcher.prepare(
                        "Add live background blur to the keyboard panel.");
        assertEquals(GboardSettingsSearchMatcher.SUMMARY,
                GboardSettingsSearchMatcher.scoreSummary("blur", summary));
        assertEquals(0, GboardSettingsSearchMatcher.scoreSummary("kybr", summary));
        assertEquals(0, GboardSettingsSearchMatcher.scoreSummary("b", summary));
    }

    @Test
    public void editDistanceCountsSwapsAsOneSlip() {
        assertEquals(1, GboardSettingsSearchMatcher.editDistance("bulr", "blur", 2));
        assertEquals(2, GboardSettingsSearchMatcher.editDistance("abcd", "abef", 2));
    }
}
