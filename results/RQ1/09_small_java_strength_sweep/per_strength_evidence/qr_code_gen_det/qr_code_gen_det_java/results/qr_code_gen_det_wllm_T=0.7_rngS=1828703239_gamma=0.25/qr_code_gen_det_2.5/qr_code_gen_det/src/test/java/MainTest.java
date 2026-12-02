
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and ensure it completes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "ASCII representation should not be null");
        assertFalse(ascii.isEmpty(), "ASCII representation should not be empty");
        assertEquals(21, ascii.split("\n").length, "ASCII representation should have 21 lines for a 21x21 matrix");
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Matrix validation should pass for correctly encoded matrix");
    }

    @Test
    public void testCorruptionRejectionDataBit() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random non-reserved data bit
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix), "Matrix validation should fail after data bit corruption");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Payload detection should throw exception after data bit corruption");
                    // Restore the bit for further checks
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one of the finder patterns
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix), "Matrix validation should fail after finder corruption");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Payload detection should throw exception after finder corruption");
                // Restore the bit for further checks
                matrix[y][x] = !matrix[y][x];
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        // Check for finder pattern and quiet zones
        return isWithin(row, col, 0, 0) || isWithin(row, col, 0, 21 - 7) || isWithin(row, col, 21 - 7, 0);
    }

    private boolean isWithin(int row, int col, int topLeftRow, int topLeftCol) {
        for (int dy = -1; dy <= 8; dy++) {
            for (int dx = -1; dx <= 8; dx++) {
                if (row == topLeftRow + dy && col == topLeftCol + dx) {
                    return true;
                }
            }
        }
        return false;
    }
}