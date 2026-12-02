import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main does not produce any output, we just ensure it completes successfully
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String asciiRender = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        // Assert that the ASCII rendering is stable and has the correct dimensions
        assertEquals(21, asciiRender.split("\n").length);
        for (String line : asciiRender.split("\n")) {
            assertEquals(21, line.length());
        }

        // Assert that the matrix is valid
        assertTrue(valid);

        // Assert that the detected payload matches the original
        assertEquals(fixture, detectedPayload);
    }

    @Test
    public void testCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip one non-reserved data bit
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!isReservedCell(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        // Validate the corrupted matrix should fail
        assertFalse(Main.validate(matrix));

        // Detecting payload from a corrupted matrix should throw an exception
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        // Validate the corrupted matrix should fail
        assertFalse(Main.validate(matrix));

        // Detecting payload from a corrupted matrix should throw an exception
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    private boolean isReservedCell(int x, int y) {
        // Check if cell (x, y) is within any of the reserved areas
        if ((x >= 0 && x <= 6 && y >= 0 && y <= 6) || // Top-left finder pattern
            (x >= 14 && x <= 20 && y >= 0 && y <= 6) || // Top-right finder pattern
            (x >= 0 && x <= 6 && y >= 14 && y <= 20)) { // Bottom-left finder pattern
            return true;
        }
        // Check for quiet zones (1-cell white area around finder patterns)
        if ((x >= -1 && x <= 7 && y >= -1 && y <= 7) || // Top-left quiet zone
            (x >= 13 && x <= 21 && y >= -1 && y <= 7) || // Top-right quiet zone
            (x >= -1 && x <= 7 && y >= 13 && y <= 21)) { // Bottom-left quiet zone
            return true;
        }
        return false;
    }
}