import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MorseDecoderTest {
    @Test
    void should_decode_one_simple_letter() {
        assertEquals("A", MorseDecoder.decode("*~"));
    }

    @Test
    void should_decode_one_simple_word() {
        assertEquals("CACA", MorseDecoder.decode("~*~*/*~/~*~*/*~"));
    }

    @Test
    void should_decode_a_sentence() {
        assertEquals("JE SUIS ENTRAIN DE CODER", MorseDecoder.decode("*~~~/*//***/**~/**/***//*/~*/~/*~*/*~/**/~*//~**/*//~*~*/~~~/~**/*/*~*"));
    }

    @Test
    void should_decode_if_have_espace_a_debut_et_a_la_fin_de_la_chaine() {
        assertEquals("COUCOU", MorseDecoder.decode(" ~*~*/~~~/ **~ /~*~*/~~~/ **~ "));
    }

    @Test
    void should_decode_if_have_special_code() {
        assertEquals("SOS", MorseDecoder.decode("***~~~***"));
    }

    @Test
    void should_decode_several_lines() {
        assertEquals("AT\nTA", MorseDecoder.decode("*~/~\n~/*~"));
    }
}
