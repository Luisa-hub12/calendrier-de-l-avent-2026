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
        byte[] bytes = new byte[blocs.length];

        for (int i = 0; i < blocs.length; i++) {
            bytes[i] = (byte) Integer.parseInt(blocs[i], 2);
        }
        return new String(bytes, StandardCharsets.UTF_8);
    }
}
