import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without throwing exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));

        // Check ASCII rendering dimensions
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip one data bit
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter one cell in a finder pattern
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }
}