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
}
