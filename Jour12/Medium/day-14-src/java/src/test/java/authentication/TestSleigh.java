package authentication;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Java6Assertions.assertThat;

public class TestSleigh {
    @Test
    void should_be_valid_if_begins_with_ELF() {
        assertThat(Sleigh.isValid("ELF-AB12-CD34-EF56Z")).isTrue();

    }

    @Test
    void should_be_valid_if_have_tree_bloc() {

    }
    @Test
    void should_be_valid_if_blocs_are_separated_by_a_dash() {

    }

    @Test
    void should_be_valid_if_blocs_have_2_capital_letters_and_2_digits() {

    }

    @Test
    void should_be_valid_if_last_bloc_have_check_letter_like_X_or_Z() {

    }

    @Test
    void should_return_X_if_sum_is_pair() {

    }

    @Test
    void should_return_Z_if_sum_is_impair() {

    }
}
