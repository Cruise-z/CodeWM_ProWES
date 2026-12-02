
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod() {
        // Call the main method and ensure it returns without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Check dimensions
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Check ASCII rendering
        assertNotNull(ascii);
        assertFalse(ascii.isEmpty());
        assertEquals(21, ascii.split("\n").length);
    }

    @Test
    public void testValidateMatrix() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Corrupt one data bit
        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix.length; x++) {
                // Skip reserved cells
                if ((x <= 6 && y <= 6) || (x >= 14 && y <= 6) || (x <= 6 && y >= 14)) {
                    continue;
                }

                // Flip one data bit
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix));
                // Restore the bit
                matrix[y][x] = !matrix[y][x];
            }
        }
    }

    @Test
    public void testDetectPayloadWithCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Verify initial detection
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        // Corrupt one data bit
        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix.length; x++) {
                // Skip reserved cells
                if ((x <= 6 && y <= 6) || (x >= 14 && y <= 6) || (x <= 6 && y >= 14)) {
                    continue;
                }

                // Flip one data bit
                matrix[y][x] = !matrix[y][x];
                // Detection should now fail
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit
                matrix[y][x] = !matrix[y][x];
            }
        }
    }

    @Test
    public void testDetectPayloadWithFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Verify initial detection
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        // Corrupt one finder pattern cell
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                // Top-left finder pattern
                matrix[y][x] = !matrix[y][x];
                // Detection should now fail
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit
                matrix[y][x] = !matrix[y][x];

                // Top-right finder pattern
                matrix[y][x + 14] = !matrix[y][x + 14];
                // Detection should now fail
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit
                matrix[y][x + 14] = !matrix[y][x + 14];

                // Bottom-left finder pattern
                matrix[y + 14][x] = !matrix[y + 14][x];
                // Detection should now fail
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit
                matrix[y + 14][x] = !matrix[y + 14][x];
            }
        }
    }
}