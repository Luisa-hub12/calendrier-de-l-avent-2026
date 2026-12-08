package workshop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

class WorkshopTest {
    private static final String TIKO = "Tiko";
    private static final String LUMA = "Luma";
    private static final String BRUM = "Brum";

    private Workshop workshop;

    @BeforeEach
    void setUp() {
        this.workshop = new Workshop();
    }

    @Test
    void timeline_should_contain_all_business_events() {
        workshop.login(TIKO);
        workshop.assemble(TIKO, 1, "train");
        workshop.login(LUMA);
        workshop.packageToys(LUMA, 3, "poupées");
        workshop.login(BRUM);
        workshop.repair(BRUM, "traîneau");
        workshop.logout(TIKO);

        assertEquals(7, workshop.events().size());
    }

    @Test
    void timeline_should_be_readable_for_humans() {
        workshop.login(TIKO);
        workshop.assemble(TIKO, 1, "train");
        workshop.logout(TIKO);

        var lines = workshop.events()
                .stream()
                .map(Object::toString)
                .toList();

        assertTrue(lines.get(0).contains("Tiko s’est connecté"));
        assertTrue(lines.get(1).contains("Tiko a assemblé 1 train"));
        assertTrue(lines.get(2).contains("Tiko s’est déconnecté"));
    }
    @Test 
    void should_be_a_good_hours() {
        var before = java.time.LocalDateTime.now();
        workshop.login(BRUM);
        workshop.assemble(BRUM, 2, "traîneau");
        workshop.logout(BRUM);

        var after = LocalDateTime.now();

        for (var event : workshop.events()) {
            var heure = event.timestamp();

            // L'heure ne doit pas être avant "before", ni après "after"
            assertFalse(heure.isBefore(before));
            assertFalse(heure.isAfter(after));
        }
    }

    @Test
    void should_use_injected_clock_for_all_events() {
        var fixedClock = Clock.fixed(
                Instant.parse("2026-12-07T10:30:00Z"),
                ZoneId.of("Europe/Paris")
        );
        var fixedWorkshop = new Workshop(fixedClock);

        fixedWorkshop.login(BRUM);
        fixedWorkshop.assemble(BRUM, 2, "traîneau");
        fixedWorkshop.logout(BRUM);

        var expectedTime = LocalDateTime.of(2026, 12, 7, 11, 30, 0);
        for (var event : fixedWorkshop.events()) {
            assertEquals(expectedTime, event.timestamp());
        }
    }

    @Test
    void timeline_should_be_in_correct_time() throws InterruptedException {
        workshop.login(LUMA);
        Thread.sleep(1000);
        workshop.repair(BRUM, "traîneau");
        workshop.login(TIKO);
        Thread.sleep(1000);
        workshop.assemble(TIKO, 1, "train");
        workshop.logout(TIKO);

        var events = workshop.events();
        assertTrue(events.get(0).timestamp().isBefore(events.get(1).timestamp()));
        assertTrue(events.get(1).timestamp().isBefore(events.get(2).timestamp()));
        assertTrue(events.get(2).timestamp().isBefore(events.get(3).timestamp()));
        assertTrue(events.get(3).timestamp().isBefore(events.get(4).timestamp()));


    }
}
