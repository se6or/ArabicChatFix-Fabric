package com.se6or.arabicchatfix;

import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.Bidi;
import com.ibm.icu.text.BidiTransform;

/**
 * Converts logical Arabic text into shaped glyphs in visual left-to-right
 * order for Bedrock chat renderers that do not apply RTL layout themselves.
 */
public final class ArabicTextProcessor {
    private ArabicTextProcessor() {}

    public static String toBedrockVisualOrder(String input) {
        if (input == null || input.isEmpty() || !containsArabic(input)) {
            return input;
        }

        try {
            BidiTransform transform = new BidiTransform();
            return transform.transform(
                    input,
                    (byte) Bidi.DIRECTION_DEFAULT_RIGHT_TO_LEFT,
                    BidiTransform.Order.LOGICAL,
                    (byte) Bidi.LTR,
                    BidiTransform.Order.VISUAL,
                    BidiTransform.Mirroring.OFF,
                    ArabicShaping.LETTERS_SHAPE
            );
        } catch (RuntimeException exception) {
            ArabicChatFix.LOGGER.warn("Arabic bidi transformation failed; using original text", exception);
            return input;
        }
    }

    private static boolean containsArabic(String text) {
        return text.codePoints().anyMatch(codePoint ->
                (codePoint >= 0x0600 && codePoint <= 0x06FF)
                || (codePoint >= 0x0750 && codePoint <= 0x077F)
                || (codePoint >= 0x08A0 && codePoint <= 0x08FF)
                || (codePoint >= 0xFB50 && codePoint <= 0xFDFF)
                || (codePoint >= 0xFE70 && codePoint <= 0xFEFF));
    }
}
