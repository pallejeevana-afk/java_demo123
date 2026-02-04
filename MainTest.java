import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    void testMainPrintsMessage() {
        // Save original System.out
        PrintStream originalOut = System.out;

        // Capture output
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        // Call main method
        Main.main(new String[]{});

        // Restore System.out
        System.setOut(originalOut);

        // Verify output
        assertEquals(
                "Hello from GitHub Java project!" + System.lineSeparator(),
                outContent.toString()
        );
    }
}
