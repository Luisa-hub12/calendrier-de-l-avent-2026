import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MessageTest {
    @Test
    void should_read_file_message() throws IOException {
        Path path = Path.of("message");
        assertTrue(Files.exists(path), "Le fichier message doit exister");

        String content = Files.readString(path);
        assertFalse(content.isBlank(), "Le contenu du fichier message ne doit pas être vide");
    }
}
