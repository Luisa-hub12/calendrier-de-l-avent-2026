import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DecodageTest {
    @Test
    void should_decode_one_letter() {
        String result = Decodage.decode("01000001");
        assertEquals("A", result);

    }

    @Test
    void should_decode_a_word() {
        String result = Decodage.decode("01000011 01000001 01000011 01000001");
        assertEquals("CACA", result);
    }

    @Test
    void should_decode_a_sentence() {
        String result = Decodage.decode("01001000 01100101 01101100 01101100 01101111 00101100 00100000 01010111 01101111 01110010 01101100 01100100 00100001");
        assertEquals("Hello, World!", result);
    }
    @Test
    void should_decode_accented_characters() {
        String result = Decodage.decode("11000011 10101001");
        assertEquals("é", result);
    }
}
