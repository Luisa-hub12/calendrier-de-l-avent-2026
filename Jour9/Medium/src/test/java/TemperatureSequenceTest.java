import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class TemperatureSequenceTest {
    @Test
    void shouldClassifyHasDormantWhenTemperaturesAreNegativeAndEqual() {
        assertThat(new TemperatureSequence(-12, -12, -12).classify()).isEqualTo(ZoneState.DORMANT);
        assertThat(new TemperatureSequence(0, 0, 0).classify()).isEqualTo(ZoneState.DORMANT);
    }

    @Test
    void shouldClassifyHasStableIfTemperaturesArePositive() {
        assertThat(new TemperatureSequence(6, 6, 6).classify()).isEqualTo(ZoneState.STABLE);
        assertThat(new TemperatureSequence(4, 2, 0).classify()).isEqualTo(ZoneState.STABLE);
    }
    @Test
    void shouldClassifyHasStableIfTemperatureMoove() {
        assertThat(new TemperatureSequence(8, 2, 10).classify()).isEqualTo(ZoneState.STABLE);
    }


    @Test
    void shouldClassifyHasReveilWhenTemperaturesAreModerate() {
        assertThat(new TemperatureSequence(-12, -8, -4).classify()).isEqualTo(ZoneState.REVEIL);
        assertThat(new TemperatureSequence(-4, 0, 6).classify()).isEqualTo(ZoneState.REVEIL);
    }

    @Test
    void shouldClassifyHasOuvertureWhenTemperaturesAreRapide() {
        assertThat(new TemperatureSequence(-4, 0, 8).classify()).isEqualTo(ZoneState.OUVERTURE);
        assertThat(new TemperatureSequence(-2, 4, 10).classify()).isEqualTo(ZoneState.OUVERTURE);
    }
    @Test
    void shouldClassifyHasDangerWhenTemperaturesDropRapidly() {
        assertThat(new TemperatureSequence(6, 8, -6).classify()).isEqualTo(ZoneState.DANGER);
        assertThat(new TemperatureSequence(9, 5, -1).classify()).isEqualTo(ZoneState.DANGER);
    }

}
