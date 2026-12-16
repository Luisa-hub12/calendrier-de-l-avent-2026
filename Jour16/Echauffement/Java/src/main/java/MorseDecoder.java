public class MorseDecoder {
    public static String decode(String morse) {
        String cleaned = morse.trim();
        if (cleaned.isEmpty())
            return "";
        String[] words = cleaned.split("   ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String[] letters = words[i].split(" ");
            // Au tour i = 0 : letters vaut ["-.-.", ".-"]
            // Au tour i = 1 : letters vaut [".-"]

            for (String letter : letters) {
                result.append(MorseCode.get(letter));
            }
            if (i < words.length - 1) {
                result.append(" ");
            }
        }
        return result.toString();
    }
}
