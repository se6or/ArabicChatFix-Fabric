package com.se6or.arabicchatfix;

import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.ArabicShapingException;

/**
 * Shapes Arabic letters while preserving logical character order.
 *
 * Bedrock performs its own bidirectional layout. Reversing the text on the
 * server as well can cause a second RTL pass and make characters overlap.
 */
public final class ArabicTextProcessor {
    private static final ArabicShaping SHAPING =
            new ArabicShaping(ArabicShaping.LETTERS_SHAPE);

    private ArabicTextProcessor() {}

    public static String toBedrockVisualOrder(String input) {
        if (input == null || input.isEmpty() || !containsArabic(input)) {
            return input;
        }

        try {
            // Shape Arabic glyphs, but leave bidi ordering to the Bedrock renderer.
            return SHAPING.shape(input);
        } catch (ArabicShapingException exception) {
            ArabicChatFix.LOGGER.warn("Arabic shaping failed; using original text", exception);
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
