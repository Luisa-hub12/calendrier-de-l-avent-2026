import java.nio.charset.StandardCharsets;

public class Decodage {
//    String binary = "1101";
//    int decimal = Integer.parseInt(binary, 2);       // binaire → décimal (13)
//    String hex = Integer.toHexString(decimal);        // décimal → hexadécimal ("d")
//    System.out.println(hex.toUpperCase());

//    public static String binaryToHex(String binary) {
//        String[] blocs = binary.trim().split("\\s+");
//        byte[] bytes = new byte[blocs.length];
//
//
//
//        return new String(bytes, StandardCharsets.UTF_8);
//    }

    public static String decode(String binary) {
        String[] blocs = binary.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String bloc : blocs) {
            int decimal = Integer.parseInt(bloc, 2);
            result.append((char) decimal);
        }
        return result.toString();
    }
}
