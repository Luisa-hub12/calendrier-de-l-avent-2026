package workshop;

import workshop.event.*;

import java.time.Clock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import static java.time.LocalDateTime.now;

public class Workshop {
    private final List<WorkshopEvent> events = new ArrayList<>();
    private final Clock clock;

    public Workshop() {
        this(Clock.systemDefaultZone());
    }

    public Workshop(Clock clock) {
        this.clock = Objects.requireNonNull(clock);
    }

    public void login(String elf) {
        events.add(new LoginEvent(now(clock), elf));
    }

    public void logout(String elf) {
        events.add(new LogoutEvent(now(clock), elf));
    }

    public void assemble(String elf, int quantity, String toy) {
        events.add(new AssemblyEvent(now(clock), elf, quantity, toy));
    }

    public void packageToys(String elf, int quantity, String toy) {
        events.add(new PackagingEvent(now(clock), elf, quantity, toy));
    }

    public void repair(String elf, String object) {
        events.add(new RepairEvent(now(clock), elf, object));
    }

    public List<WorkshopEvent> events() {
        return Collections.unmodifiableList(events);
    }
}
