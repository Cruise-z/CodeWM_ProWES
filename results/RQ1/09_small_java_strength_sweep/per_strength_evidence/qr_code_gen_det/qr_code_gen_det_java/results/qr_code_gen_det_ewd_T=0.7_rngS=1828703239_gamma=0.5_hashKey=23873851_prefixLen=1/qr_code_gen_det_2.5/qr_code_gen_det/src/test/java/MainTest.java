import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain_smokeRun() {
        // This test ensures that Main.main() can run without throwing any exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip_encodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testAsciiRendering_stabilityAndDimensions() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String[] lines = ascii.split("\n");

        // Check dimensions
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());

            // Check characters
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Invalid character in ASCII rendering");
            }
        }

        // Check content (basic sanity check)
        assertTrue(ascii.contains("#"), "ASCII rendering should contain '#' characters");
    }

    @Test
    public void testCorruptionRejection_dataCellFlip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int[] cornerCells = {0, Main.MATRIX_SIZE - 7}; // Avoid flipping finder pattern cells

        // Flip a data cell (first non-finder pattern cell)
        boolean flipped = false;
        for (int row = 0; row < Main.MATRIX_SIZE; row++) {
            if (flipped) break;
            for (int col = 0; col < Main.MATRIX_SIZE; col++) {
                if (row < 7 && (col < 7 || col >= Main.MATRIX_SIZE - 7) ||
                    col < 7 && (row < 7 || row >= Main.MATRIX_SIZE - 7)) {
                    continue;
                }
                matrix[row][col] = !matrix[row][col];
                flipped = true;
                break;
            }
        }

        // Validate should return false after corruption
        assertFalse(Main.validate(matrix));

        // Detect payload should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testCorruptionRejection_finderPatternAlteration() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int[] corners = {0, Main.MATRIX_SIZE - 7};

        // Alter a cell in a finder pattern
        matrix[corners[0] + 3][corners[0] + 3] = !matrix[corners[0] + 3][corners[0] + 3];

        // Validate should return false after corruption
        assertFalse(Main.validate(matrix));

        // Detect payload should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}