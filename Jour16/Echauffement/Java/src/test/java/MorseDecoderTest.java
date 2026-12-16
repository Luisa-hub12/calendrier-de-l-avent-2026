import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MorseDecoderTest {
    @Test
    void should_decode_one_simple_letter() {
        String decoded = MorseDecoder.decode(".-");
        assertEquals("A", decoded);
    }
}
