import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class TemperatureSequenceTest {
    @Test
    void shouldClassiifyHasDormantWhenTemperaturesAreNegativeAndEqual() {
        assertThat(new TemperatureSequence(-12, -12, -12).classify()).isEqualTo(ZoneState.DORMANT);
        assertThat(new TemperatureSequence(0, 0, 0).classify()).isEqualTo(ZoneState.DORMANT);
    }
}
