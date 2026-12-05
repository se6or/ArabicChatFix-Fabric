package com.se6or.arabicchatfix;

import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.ArabicShapingException;
import com.ibm.icu.text.Bidi;

/**
 * Converts logical Arabic text into shaped glyph forms and visual RTL order
 * for clients whose chat renderer does not perform Arabic shaping.
 */
public final class ArabicTextProcessor {
    private static final ArabicShaping SHAPER = new ArabicShaping(
            ArabicShaping.LETTERS_SHAPE | ArabicShaping.TEXT_DIRECTION_LOGICAL);

    private ArabicTextProcessor() {}

    public static String toBedrockVisualOrder(String input) {
        if (input == null || input.isEmpty() || !containsArabic(input)) {
            return input;
        }

        try {
            String shaped = SHAPER.shape(input);
            Bidi bidi = new Bidi();
            bidi.setPara(shaped, (byte) Bidi.DIRECTION_DEFAULT_RIGHT_TO_LEFT, null);
            return bidi.writeReordered(Bidi.DO_MIRRORING | Bidi.OPTION_REMOVE_CONTROLS);
        } catch (ArabicShapingException | RuntimeException exception) {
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
