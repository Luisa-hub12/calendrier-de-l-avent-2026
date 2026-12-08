package workshop;

import static java.lang.System.nanoTime;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * FakeTimer
 */
public class FakeTimer implements Timer {
    private final LocalDateTime startDateTime;
    private final long startNanoTime;

    public FakeTimer(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
        this.startNanoTime = nanoTime();
    }

    @Override
    public LocalDateTime now() {
        long elapsedNanos = nanoTime() - startNanoTime;
        var elapsed = Duration.ofNanos(elapsedNanos);
        return startDateTime.plus(elapsed);
    }
}
