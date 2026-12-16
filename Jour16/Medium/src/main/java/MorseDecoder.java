public class MorseDecoder {
    public static String decode(String morse) {
        if (morse == null || morse.isBlank()) {
            return "";
        }

        String[] lines = morse.split("\\R");
        StringBuilder output = new StringBuilder();

        for (String line : lines) {
            String decodedLine = decodeLine(line);
            if (decodedLine.isEmpty()) {
                continue;
            }
            if (!output.isEmpty()) {
                output.append("\n");
            }
            output.append(decodedLine);
        }

        return output.toString();
    }

    private static String decodeLine(String line) {
        String cleaned = line.replaceAll("\\s+", "");
        if (cleaned.isEmpty()) {
            return "";
        }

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