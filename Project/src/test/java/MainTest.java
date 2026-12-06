import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void printsOneHundredLines() {
        PrintStream original = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();

        try {
            System.setOut(
                new PrintStream(captured, true, StandardCharsets.UTF_8)
            );

            Main.main(new String[0]);
        } finally {
            System.setOut(original);
        }

        String[] lines = captured.toString(StandardCharsets.UTF_8)
                                 .trim()
                                 .split("\\R");

        assertEquals(100, lines.length);
        assertEquals("1", lines[0]);
        assertEquals("Fizz", lines[2]);
        assertEquals("Buzz", lines[4]);
        assertEquals("FizzBuzz", lines[14]);
        assertEquals("Fizz", lines[98]);
        assertEquals("Buzz", lines[99]);
    }
}