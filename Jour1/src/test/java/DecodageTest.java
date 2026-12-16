import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DecodageTest {
    @Test
    void should_decode_one_letter() {
        String result = Decodage.decode("01000001");
        assertEquals("A", result);

    }
}
