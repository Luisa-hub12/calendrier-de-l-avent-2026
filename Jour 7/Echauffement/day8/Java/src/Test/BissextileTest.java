import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class BissextileTest {
    @Test
    void testBissextile() {
        assertThat(bissextile.estBissextile(2000)).isTrue();
        assertThat(bissextile.estBissextile(1900)).isFalse();
        assertThat(bissextile.estBissextile(2004)).isTrue();
        assertThat(bissextile.estBissextile(2001)).isFalse();
        assertThat(bissextile.estBissextile(1600)).isTrue();
        assertThat(bissextile.estBissextile(4000)).isTrue();
    }
}
