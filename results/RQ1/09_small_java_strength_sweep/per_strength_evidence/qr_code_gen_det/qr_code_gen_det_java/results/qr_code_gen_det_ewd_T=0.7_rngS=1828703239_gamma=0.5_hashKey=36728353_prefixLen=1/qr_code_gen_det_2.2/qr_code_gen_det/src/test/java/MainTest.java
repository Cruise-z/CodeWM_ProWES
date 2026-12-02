import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMainSmoke() {
        // Smoke test to ensure main does not throw any exceptions
        Main.main(new String[0]);
    }

    @Test
    void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip one data bit
        int flippedRow = 8; // Example row, not a reserved cell
        int flippedCol = 8; // Example column, not a reserved cell
        matrix[flippedRow][flippedCol] = !matrix[flippedRow][flippedCol];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Alter one cell in the top-left finder pattern
        int alteredRow = 0; // Example row within top-left finder
        int alteredCol = 0; // Example column within top-left finder
        matrix[alteredRow][alteredCol] = !matrix[alteredRow][alteredCol];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}