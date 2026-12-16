public class MorseDecoder {
    public static String decode(String morse) {
        if (morse == null || morse.isBlank()) {
            return "";
        }

        String cleaned = morse.replaceAll("\\s+", "");
        String[] words = cleaned.split("//");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (word.isEmpty()) {
                continue;
            }
            if (!result.isEmpty()) {
                result.append(" ");
            }
            String[] letters = word.split("/");
            for (String letter : letters) {
                if (letter.isEmpty()) {
                    continue;
                }
                String decoded = MorseCode.get(letter);
                result.append(decoded != null ? decoded : "[" + letter + "]");
            }
        }

        return result.toString();
    }
}