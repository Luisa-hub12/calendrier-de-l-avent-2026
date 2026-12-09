import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class PortalDetector {

    private static final List<ZoneState> DISPLAY_ORDER = List.of(
            ZoneState.DANGER,
            ZoneState.DORMANT,
            ZoneState.OUVERTURE,
            ZoneState.REVEIL,
            ZoneState.STABLE
    );

    public static Map<ZoneState, Long> countStates(Path filePath) throws IOException {
        try (Stream<String> lines = Files.lines(filePath)) {
            return countStates(lines);
        }
    }

    public static Map<ZoneState, Long> countStates(Stream<String> lines) {
        Map<ZoneState, Long> counts = new EnumMap<>(ZoneState.class);
        for (ZoneState state : ZoneState.values()) {
            counts.put(state, 0L);
        }

        lines.map(String::trim)
                .filter(line -> !line.isEmpty())
                .map(TemperatureSequence::parse)
                .map(TemperatureSequence::classify)
                .forEach(state -> counts.merge(state, 1L, Long::sum));

        return counts;
    }

    public static String formatSummary(Map<ZoneState, Long> counts) {
        StringBuilder sb = new StringBuilder();
        for (ZoneState state : DISPLAY_ORDER) {
            if (!sb.isEmpty()) {
                sb.append(System.lineSeparator());
            }
            String label = state == ZoneState.REVEIL ? "RÉVEIL" : state.name();
            sb.append(label).append(": ").append(counts.getOrDefault(state, 0L));
        }
        return sb.toString();
    }

    public static void main(String[] args) throws IOException {
        Path inputPath = args.length > 0 ? Path.of(args[0]) : Path.of("measures");
        Map<ZoneState, Long> counts = countStates(inputPath);
        System.out.println(formatSummary(counts));
    }
}
