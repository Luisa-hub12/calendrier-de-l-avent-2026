import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class PortalDetector {

    public static String analyze(List<String> lines) {
        int danger = 0;
        int dormant = 0;
        int ouverture = 0;
        int reveil = 0;
        int stable = 0;

        for (String line : lines) {
            if (line.isBlank()) {
                continue;
            }
            TemperatureSequence sequence = TemperatureSequence.parse(line);
            switch (sequence.classify()) {
                case DANGER -> danger++;
                case DORMANT -> dormant++;
                case OUVERTURE -> ouverture++;
                case REVEIL -> reveil++;
                case STABLE -> stable++;
            }
        }

        return "DANGER: " + danger + "\n"
                + "DORMANT: " + dormant + "\n"
                + "OUVERTURE: " + ouverture + "\n"
                + "RÉVEIL: " + reveil + "\n"
                + "STABLE: " + stable;
    }

    public static void main(String[] args) throws IOException {
        Path path = args.length > 0 ? Path.of(args[0]) : Path.of("measures");
        List<String> lines = Files.readAllLines(path);
        System.out.println(analyze(lines));
    }
}
