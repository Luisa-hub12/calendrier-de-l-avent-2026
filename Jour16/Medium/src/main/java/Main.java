public class Main {
    public static void main(String[] args) {
        String message = """
            *~***/~*~*/*~*/*~~/***/~~*//~**/*~**/*~~/*~**/***/~~
            /~*/*~**/*~~**/*~**/*~~/*~*//~*/*~**/*~**/*~**/*~~
            /~*~/*~*/*~~/*~*//**~/***~/*~~/*~*/**~//**~/*~*/*
            /~~**/*~~**//**~/*~~/*~*/***~/*~~//
            """;

        System.out.println(MorseDecoder.decode(message));
    }
}
