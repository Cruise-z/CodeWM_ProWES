
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod_smokeTest() {
        // Call the main method and ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload_roundtripTest() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload must match the original payload after encode and decode.");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII must not be null.");
        assertFalse(ascii.isEmpty(), "Rendered ASCII must not be empty.");
        assertEquals(21 * (21 + 1), ascii.length(), "Rendered ASCII must have exactly 462 characters (21 lines each with 21 characters and a newline).");
    }

    @Test
    public void testValidate_dataCellCorruptionTest() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random data bit
        for (int y = 0; y < Main.ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.SIZE; x++) {
                // Avoid finder pattern and quiet zones
                if (!((x < 9 && y < 9) || (x < 9 && y > 11) || (x > 11 && y < 9))) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix), "Matrix must be invalid if any data bit is corrupted.");
                    // Restore the bit for further tests
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testValidate_finderPatternCorruptionTest() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one of the finder patterns
        for (int dy = -1; dy <= 7; dy++) {
            for (int dx = -1; dx <= 7; dx++) {
                // Top-left finder pattern at (0,0)
                int y = 0 + dy;
                int x = 0 + dx;
                if (y >= 0 && y < Main.ModuleMatrix.SIZE && x >= 0 && x < Main.ModuleMatrix.SIZE) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix), "Matrix must be invalid if any part of the finder pattern is corrupted.");
                    // Restore the bit for further tests
                    matrix[y][x] = !matrix[y][x];
                }

                // Top-right finder pattern at (0,14)
                y = 0 + dy;
                x = 14 + dx;
                if (y >= 0 && y < Main.ModuleMatrix.SIZE && x >= 0 && x < Main.ModuleMatrix.SIZE) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix), "Matrix must be invalid if any part of the finder pattern is corrupted.");
                    // Restore the bit for further tests
                    matrix[y][x] = !matrix[y][x];
                }

                // Bottom-left finder pattern at (14,0)
                y = 14 + dy;
                x = 0 + dx;
                if (y >= 0 && y < Main.ModuleMatrix.SIZE && x >= 0 && x < Main.ModuleMatrix.SIZE) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix), "Matrix must be invalid if any part of the finder pattern is corrupted.");
                    // Restore the bit for further tests
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }
}