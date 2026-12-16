import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        String binary = Files.readString(Path.of("message"));
        String decoded = Decodage.decode(binary);
        System.out.println(decoded);

    }
}
