package authentication;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.stream.Stream;

import static org.assertj.core.api.Java6Assertions.assertThat;

public class TestSleigh {
    @Test
    void should_be_valid_if_begins_with_ELF() {
        assertThat(Sleigh.isValid("ELF-AB12-CD34-EF56Z")).isTrue();
        assertThat(Sleigh.isValid("ABC-AB12-CD34-EF56Z")).isFalse();

    }

    @Test
    void should_be_valid_if_have_tree_bloc() {
        assertThat(Sleigh.isValid("ELF-AB12-CD34-EF56Z")).isTrue();
        assertThat(Sleigh.isValid("ELF-AB12-EF56Z")).isFalse();

    }
    @Test
    void should_be_valid_if_blocs_are_separated_by_a_dash() {
        assertThat(Sleigh.isValid("ELF-AB12-CD34-EF56Z")).isTrue();
        assertThat(Sleigh.isValid("ELFAB12CD34EF56Z")).isFalse();

    }

    @Test
    void should_be_valid_if_blocs_have_2_capital_letters_and_2_digits() {
        assertThat(Sleigh.isValid("ELF-AB12-CD34-EF56Z")).isTrue();
        assertThat(Sleigh.isValid("ELF-ABCD-CDEF-EFGHZ")).isFalse();
        assertThat(Sleigh.isValid("ELF-ab12-CD34-EF56Z")).isFalse();
        assertThat(Sleigh.isValid("ELF-AB1-CD34-EF56Z")).isFalse();

    }

    @Test
    void should_be_valid_if_last_bloc_have_check_letter_like_X_or_Z() {
        assertThat(Sleigh.isValid("ELF-AB12-CD34-EF56Z")).isTrue();
        assertThat(Sleigh.isValid("ELF-AB12-CD34-EF56Y")).isFalse();

    }

    @Test
    void should_return_X_if_sum_is_impair() {
        assertThat(Sleigh.isValid("ELF-AB12-CD34-EF56Z")).isTrue();
        assertThat(Sleigh.isValid("ELF-AB12-CD34-EF56X")).isFalse();

    }

    @Test
    void should_return_Z_if_sum_is_pair() {
        assertThat(Sleigh.isValid("ELF-ZZ99-AA00-BB11X")).isTrue();
        assertThat(Sleigh.isValid("ELF-ZZ99-AA00-BB11Z")).isFalse();

    }

    @Test
    void should_be_invalid_if_null_or_empty() {
        assertThat(Sleigh.isValid(null)).isFalse();
        assertThat(Sleigh.isValid("")).isFalse();
        assertThat(Sleigh.isValid("   ")).isFalse();
    }
    @Test
    void should_read_codes_from_file() throws URISyntaxException, IOException {
        try (Stream<String> lines = FileUtils.getInputAsStream("codes")) {
            long validCount = lines.filter(Sleigh::isValid).count();
            assertThat(validCount).isEqualTo(499_718L);
        }
    }
}
