package com.akshaykadam.pixelboard.patches.gboard.features.clipboard

import com.akshaykadam.pixelboard.patches.shared.Constants.GBOARD_18610_RELEASE
import com.akshaykadam.pixelboard.patches.shared.Constants.GBOARD_1883_RELEASE
import com.akshaykadam.pixelboard.patches.shared.Constants.GBOARD_1884_BETA

// Google's pin tip says unpinned clips are deleted after 1 hour, but PixelBoard retention
// is 24 or 48 hours. Give every locale the same tip for both retentions, so
// GboardClipboardRetentionTextRuntime can show the one that matches: Google's tip with only
// its duration changed. A locale below has no duration for gets just the tip's first
// sentence, "Touch and hold a clip to pin it.", as does a 48-hour tip whose 24-hour
// duration carries no numeral that can be rewritten to 48.
private const val PIN_TIP = "string_0x7f1401a6" // "Touch and hold a clip to pin it. Unpinned clips will be deleted after 1 hour." (18.5.3)
private const val PIN_TIP_1863 = "string_0x7f1401a5" // (18.6.3)
internal const val PIN_TIP_SHORT = "pixelboard_clipboard_pin_tip_short"
internal const val PIN_TIP_24_HOURS = "pixelboard_clipboard_pin_tip_24h"
internal const val PIN_TIP_48_HOURS = "pixelboard_clipboard_pin_tip_48h"

private val SENTENCE_ENDS = listOf("。", "।", "။", "።", "։", "۔", "។")
private val PERIOD_BEFORE_SPACE = Regex("""\.(?=\s)""")
private val PIN_TIP_1883_REGEX = Regex("""<string name="string_0x7f1401a4">(.*?)</string>""")
private val PIN_TIP_18610_REGEX = Regex("""<string name="string_0x7f1401a3">(.*?)</string>""")
private val PIN_TIP_REGEX = Regex("""<string name="(?:$PIN_TIP|$PIN_TIP_1863)">(.*?)</string>""")

/** Google's duration in a locale's pin tip, and what it becomes at 24 hours. */
internal class PinTipDurations(
    val oneHour: String,
    val hours24: String,
) {
    /**
     * The 48-hour duration: [hours24] with its numeral rewritten (24 and 48 take the
     * same noun form in these locales), or null when [hours24] has no known numeral,
     * in which case the short tip is shown at 48 hours instead.
     */
    val hours48: String? = NUMERAL_24_TO_48.firstNotNullOfOrNull { (from, to) ->
        hours24.takeIf { it.contains(from) }?.replaceFirst(from, to)
    }
}

private val NUMERAL_24_TO_48 = listOf(
    "24" to "48",
    "২৪" to "৪৮", // Bengali digits
    "၂၄" to "၄၈", // Myanmar digits
    "۲۴" to "۴۸", // Extended Arabic-Indic digits (Persian)
    "२४" to "४८", // Devanagari digits
)

private fun d(oneHour: String, hours24: String) = PinTipDurations(oneHour, hours24)

/** Keyed by resource folder. Each `oneHour` appears exactly once in that folder's stock tip. */
internal val PIN_TIP_DURATIONS: Map<String, PinTipDurations> = mapOf(
    "values" to d("1 hour", "24 hours"),
    "values-af" to d("1 uur", "24 uur"),
    "values-am" to d("1 ሰዓት", "24 ሰዓት"),
    "values-ar" to d("ساعة واحدة", "24 ساعة"),
    "values-as" to d("1 ঘণ্টা", "24 ঘণ্টা"),
    "values-az" to d("1 saat", "24 saat"),
    "values-b+es+419" to d("Después de una hora", "Después de 24 horas"),
    "values-b+my+Qaag" to d("၁ နာရီ", "၂၄ နာရီ"),
    "values-b+sr+Latn" to d("posle sat vremena", "posle 24 sata"),
    "values-be" to d("праз гадзіну", "праз 24 гадзіны"),
    "values-bg" to d("1 час", "24 часа"),
    "values-bn" to d("১ ঘণ্টা", "২৪ ঘণ্টা"),
    "values-bs" to d("nakon jednog sata", "nakon 24 sata"),
    "values-ca" to d("al cap d'una hora", "al cap de 24 hores"),
    "values-cs" to d("po hodině", "po 24 hodinách"),
    "values-da" to d("1 time", "24 timer"),
    "values-de" to d("nach einer Stunde", "nach 24 Stunden"),
    "values-el" to d("1 ώρα", "24 ώρες"),
    "values-en-rGB" to d("1 hour", "24 hours"),
    "values-es" to d("al cabo de una hora", "al cabo de 24 horas"),
    "values-et" to d("ühe tunni pärast", "24 tunni pärast"),
    "values-eu" to d("ordubeteren buruan", "24 orduren buruan"),
    "values-fa" to d("۱ ساعت", "۲۴ ساعت"),
    "values-fi" to d("tunnin kuluttua", "24 tunnin kuluttua"),
    "values-fr" to d("au bout d'une heure", "au bout de 24 heures"),
    "values-fr-rCA" to d("au bout d'une heure", "au bout de 24 heures"),
    "values-gl" to d("1 hora", "24 horas"),
    "values-gu" to d("1 કલાક", "24 કલાક"),
    "values-hi" to d("एक घंटे बाद", "24 घंटे बाद"),
    "values-hr" to d("nakon sat vremena", "nakon 24 sata"),
    "values-hu" to d("egy óra elteltével", "24 óra elteltével"),
    "values-hy" to d("1 ժամից", "24 ժամից"),
    "values-in" to d("1 jam", "24 jam"),
    "values-is" to d("1 klukkustund", "24 klukkustundir"),
    "values-it" to d("dopo un'ora", "dopo 24 ore"),
    "values-iw" to d("כעבור שעה", "כעבור 24 שעות"),
    "values-ja" to d("1 時間後", "24 時間後"),
    "values-ka" to d("1 საათის", "24 საათის"),
    "values-kk" to d("1 сағаттан", "24 сағаттан"),
    "values-km" to d("1 ម៉ោង", "24 ម៉ោង"),
    "values-kn" to d("1 ಗಂಟೆಯ ನಂತರ", "24 ಗಂಟೆಗಳ ನಂತರ"),
    "values-ko" to d("1시간 후", "24시간 후"),
    "values-ky" to d("1 сааттан", "24 сааттан"),
    // Google's Lao tip says 1 day (ມື້) where every other locale says 1 hour.
    "values-lo" to d("1 ມື້", "24 ຊົ່ວໂມງ"),
    "values-lt" to d("po 1 valandos", "po 24 valandų"),
    "values-lv" to d("pēc stundas", "pēc 24 stundām"),
    "values-mk" to d("по 1 час", "по 24 часа"),
    "values-ml" to d("ഒരു മണിക്കൂറിന് ശേഷം", "24 മണിക്കൂറിന് ശേഷം"),
    "values-mn" to d("1 цагийн дараа", "24 цагийн дараа"),
    "values-mr" to d("एका तासानंतर", "24 तासांनंतर"),
    "values-ms" to d("selepas sejam", "selepas 24 jam"),
    "values-my" to d("၁ နာရီ", "၂၄ နာရီ"),
    "values-my-rZG" to d("၁ နာရီ", "၂၄ နာရီ"),
    "values-nb" to d("etter én time", "etter 24 timer"),
    "values-ne" to d("१ घन्टापछि", "२४ घन्टापछि"),
    "values-nl" to d("na één uur", "na 24 uur"),
    "values-or" to d("1 ଘଣ୍ଟା", "24 ଘଣ୍ଟା"),
    "values-pa" to d("1 ਘੰਟੇ ਬਾਅਦ", "24 ਘੰਟੇ ਬਾਅਦ"),
    "values-pl" to d("po godzinie", "po 24 godzinach"),
    "values-pt-rBR" to d("após uma hora", "após 24 horas"),
    "values-pt-rPT" to d("após 1 hora", "após 24 horas"),
    "values-ro" to d("după o oră", "după 24 de ore"),
    "values-ru" to d("через час", "через 24 часа"),
    "values-si" to d("පැයකට පසු", "පැය 24කට පසු"),
    "values-sk" to d("po hodine", "po 24 hodinách"),
    "values-sl" to d("po eni uri", "po 24 urah"),
    "values-sq" to d("pas 1 ore", "pas 24 orësh"),
    "values-sr" to d("после сат времена", "после 24 сата"),
    "values-sv" to d("efter en timme", "efter 24 timmar"),
    "values-sw" to d("baada ya saa 1", "baada ya saa 24"),
    "values-ta" to d("1 மணிநேரத்திற்குப்", "24 மணிநேரத்திற்குப்"),
    "values-te" to d("ఒక గంట తర్వాత", "24 గంటల తర్వాత"),
    "values-th" to d("1 ชั่วโมง", "24 ชั่วโมง"),
    "values-tl" to d("1 oras", "24 na oras"),
    "values-tr" to d("1 saat sonra", "24 saat sonra"),
    "values-uk" to d("через 1 годину", "через 24 години"),
    "values-ur" to d("1 گھنٹے کے بعد", "24 گھنٹے کے بعد"),
    "values-uz" to d("1 soatdan keyin", "24 soatdan keyin"),
    "values-vi" to d("sau 1 giờ", "sau 24 giờ"),
    "values-zh" to d("1 小时", "24 小时"),
    "values-zh-rHK" to d("1 小時", "24 小時"),
    "values-zh-rTW" to d("1 小時", "24 小時"),
    "values-zu" to d("kwehora elingu-1", "kwamahora angu-24"),
)

/**
 * Adds the pin tips for PixelBoard's other retentions to one strings.xml, leaving everything
 * else untouched. [folder] is the strings.xml's resource folder, such as "values-fr".
 */
internal fun addPinTips(xml: String, folder: String, version: String? = null): String {
    if (xml.contains("name=\"$PIN_TIP_SHORT\"")) return xml
    val pattern = when (version) {
        // 18.8.4-beta pin tip ID is unchanged (0x7f1401a4, value-verified).
        GBOARD_1884_BETA, GBOARD_1883_RELEASE -> PIN_TIP_1883_REGEX
        GBOARD_18610_RELEASE -> PIN_TIP_18610_REGEX
        else -> PIN_TIP_REGEX
    }
    val tip = pattern.find(xml)?.groupValues?.get(1)?.let(::decodeUnicodeEscapes) ?: return xml
    val end = xml.lastIndexOf("</resources>")
    if (end < 0) return xml
    val tips = buildString {
        appendString(PIN_TIP_SHORT, firstSentence(tip))
        val durations = PIN_TIP_DURATIONS[folder]
        if (durations != null) {
            withDuration(tip, durations.oneHour, durations.hours24)?.let { appendString(PIN_TIP_24_HOURS, it) }
            durations.hours48?.let { hours48 ->
                withDuration(tip, durations.oneHour, hours48)?.let { appendString(PIN_TIP_48_HOURS, it) }
            }
        }
    }
    return xml.substring(0, end) + tips + xml.substring(end)
}

private val UNICODE_ESCAPE = Regex("""(?<!\\)\\u([0-9a-fA-F]{4})""")

/**
 * The patcher hands strings.xml over with non-ASCII text written as Java-style escapes (a
 * backslash, "u" and four hex digits), which Android also accepts. Turn them back into
 * characters so sentences and durations can be found.
 */
internal fun decodeUnicodeEscapes(value: String): String =
    UNICODE_ESCAPE.replace(value) { it.groupValues[1].toInt(16).toChar().toString() }

private fun StringBuilder.appendString(name: String, value: String) {
    append("    <string name=\"").append(name).append("\">").append(value).append("</string>\n")
}

/**
 * Swaps the tip's one-hour duration for [duration], or returns null when the tip does not
 * contain it exactly once (a Gboard update reworded it), so the short tip is shown instead.
 */
internal fun withDuration(tip: String, oneHour: String, duration: String): String? {
    for (stock in listOf(oneHour, oneHour.replace("'", "\\'")).distinct()) {
        val index = tip.indexOf(stock)
        if (index >= 0 && tip.indexOf(stock, index + 1) < 0) {
            return tip.substring(0, index) + duration + tip.substring(index + stock.length)
        }
    }
    return null
}

/** Keeps the first sentence ("Touch and hold a clip to pin it.") of a two-sentence string. */
internal fun firstSentence(value: String): String {
    val ends = SENTENCE_ENDS.mapNotNull { end ->
        value.indexOf(end).takeIf { it >= 0 }?.plus(end.length)
    } + listOfNotNull(PERIOD_BEFORE_SPACE.find(value)?.range?.last?.plus(1))
    val end = ends.minOrNull()
    if (end != null) return value.substring(0, end)
    if (value.endsWith(".") || SENTENCE_ENDS.any(value::endsWith)) return value
    // Thai separates sentences with a space instead of punctuation.
    val space = value.indexOf(' ')
    return if (space > 0) value.substring(0, space) else value
}
