import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        Main.main(new String[]{});
        // This is a smoke test to ensure main runs without throwing exceptions
    }

    @Test
    public void testRoundtrip() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        assertTrue(Main.validate(matrix));
        assertEquals(fixturePayload, Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRenderingStability() {
        String fixturePayload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);
        String asciiRepresentation = Main.renderAscii(matrix);

        assertNotNull(asciiRepresentation);
        assertEquals(21, asciiRepresentation.split("\n").length);
        for (String line : asciiRepresentation.split("\n")) {
            assertEquals(21, line.length());
            for (char ch : line.toCharArray()) {
                assertTrue(ch == '.' || ch == '#', "Invalid character in ASCII representation: " + ch);
            }
        }
    }

    @Test
    public void testCorruptionRejection() {
        String fixturePayload = "DATA";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Flip one bit in the matrix
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixturePayload = "DATA";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Alter a cell in one of the finder patterns
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }
}