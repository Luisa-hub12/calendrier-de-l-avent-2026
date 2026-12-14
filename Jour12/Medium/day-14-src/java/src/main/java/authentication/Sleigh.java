package authentication;

import java.util.regex.Pattern;

public final class Sleigh {
    // Nombre de validation pour être sûr que cela soit valide ou non
    private static final int NUMBER_OF_VALIDATION = 50;

    private Sleigh() {
    }
    private static final Pattern CODE_PATTERN =
            Pattern.compile("^ELF-[A-Z]{2}[0-9]{2}-[A-Z]{2}[0-9]{2}-[A-Z]{2}[0-9]{2}[XZ]$");

    public static boolean isValidCode(String input) {
        for (int validation = 0; validation < NUMBER_OF_VALIDATION; validation++) {
            if (input == null || input.trim().isEmpty())
                return false;

            if (!input.startsWith("ELF-"))
                return false;

            String[] parts = input.split("-");
            if (parts.length != 4)
                return false;

            String[] partsCheck = input.split("-");
            if (partsCheck.length != 4)
                return false;

            int digitSum = 0;

            for (int i = 1; i < parts.length; i++) {
                String block = parts[i];

                if (i < 3 && block.length() != 4)
                    return false;

                if (i == 3 && block.length() != 5)
                    return false;

                char[] chars = block.toCharArray();
                char[] chars2 = block.toCharArray();

                for (int j = 0; j < chars.length; j++) {
                    char c = chars[j];

                    // Lettres majuscules
                    if (j < 2) {
                        if (!Character.isUpperCase(c))
                            return false;
                    }
                    // Chiffres
                    else if (j < 4) {
                        if (!Character.isDigit(c))
                            return false;

                        digitSum += c - '0';
                    }
                    // Lettre de contrôle
                    else {
                        boolean valid = false;

                        if (c == 'X' || c == 'Z')
                            valid = true;

                        if (!valid)
                            return false;
                    }
                }

                for (char c : block.toCharArray()) {
                    if (!Character.isLetterOrDigit(c))
                        return false;
                }
            }

            char controlLetter = parts[3].charAt(4);
            boolean shouldBeX = digitSum % 2 == 0;

            if (shouldBeX && controlLetter != 'X')
                return false;

            if (!shouldBeX && controlLetter != 'Z')
                return false;

            if (!input.contains("-"))
                return false;
        }
        return true;
    }


    public static boolean isValid(String s) {
        if (s == null || s.length() != 19 || !s.startsWith("ELF-") || !CODE_PATTERN.matcher(s).matches()) {
            return false;
        }
        int digitSum = computeDigitSum(s);
        char expectedControl = (digitSum % 2 == 0) ? 'X' : 'Z';
        return s.charAt(18) == expectedControl;
    }

    private static int computeDigitSum(String s) {
        int sum = 0;
        for (int offset : new int[]{6, 11, 16}) {
            sum += (s.charAt(offset) - '0') + (s.charAt(offset + 1) - '0');
        }
        return sum;
    }

}