public class MorseDecoder {
    public static String decode(String morse) {
        String cleaned = morse.trim().replaceAll("\\s+", "/");
        if (cleaned.isEmpty())
            return "";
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
                if (decoded == null && letter.length() > 4) {
                    decoded = MorseCode.get(letter.substring(1));
                }
                result.append(decoded != null ? decoded : "[" + letter + "]");
            }
        }
        return result.toString();
    }
}
