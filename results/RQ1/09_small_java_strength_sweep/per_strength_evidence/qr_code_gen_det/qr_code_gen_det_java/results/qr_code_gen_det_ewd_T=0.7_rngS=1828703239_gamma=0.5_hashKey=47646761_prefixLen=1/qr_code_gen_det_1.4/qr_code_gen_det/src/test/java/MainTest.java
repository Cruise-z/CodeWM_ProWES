import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with no arguments; ensure it runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayloadRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testRenderAsciiStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(21, asciiRendering.split("\n").length);
        for (String line : asciiRendering.split("\n")) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip one data bit (not a reserved cell)
        int flippedRow = 9; // Example row
        int flippedCol = 9; // Example column
        matrix[flippedRow][flippedCol] = !matrix[flippedRow][flippedCol];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("FINDER");
        // Alter a cell in the top-left finder pattern
        int alteredRow = 1; // Example row within finder pattern
        int alteredCol = 1; // Example column within finder pattern
        matrix[alteredRow][alteredCol] = !matrix[alteredRow][alteredCol];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }
}