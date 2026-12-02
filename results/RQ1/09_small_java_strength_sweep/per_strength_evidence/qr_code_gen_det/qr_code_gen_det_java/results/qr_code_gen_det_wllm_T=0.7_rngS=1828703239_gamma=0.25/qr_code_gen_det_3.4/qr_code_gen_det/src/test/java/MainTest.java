
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and ensure it completes successfully without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Check that the matrix has the expected dimensions
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Check that the ASCII representation is valid
        assertNotNull(ascii);
        assertFalse(ascii.isEmpty());
        assertEquals(21, ascii.split("\n").length);
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Check that the matrix is valid after encoding
        assertTrue(Main.validate(matrix));

        // Check that flipping a data bit causes the matrix to become invalid
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                // Skip reserved cells
                if (isReservedCell(y, x)) {
                    continue;
                }

                // Flip the bit
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix));
                // Restore the bit
                matrix[y][x] = !matrix[y][x];
            }
        }
    }

    @Test
    public void testDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);

        // Check that the detected payload matches the original payload
        assertEquals(payload, detectedPayload);

        // Check that altering the matrix to flip a data bit causes detection to fail
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                // Skip reserved cells
                if (isReservedCell(y, x)) {
                    continue;
                }

                // Flip the bit
                matrix[y][x] = !matrix[y][x];
                Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                assertNotNull(exception);
                // Restore the bit
                matrix[y][x] = !matrix[y][x];
            }
        }

        // Check that altering a finder pattern causes detection to fail
        for (int y : new int[]{0, 0, 14}) {
            for (int x : new int[]{0, 14, 0}) {
                // Alter the center cell of the finder pattern
                matrix[y + 3][x + 3] = !matrix[y + 3][x + 3];
                Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                assertNotNull(exception);
                // Restore the altered cell
                matrix[y + 3][x + 3] = !matrix[y + 3][x + 3];
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        for (int y : new int[]{0, 7, 14}) {
            for (int x : new int[]{0, 7, 14}) {
                // Check if within the finder pattern or quiet zone boundaries
                if (Math.abs(row - y) <= 8 && Math.abs(col - x) <= 8) {
                    return true;
                }
            }
        }
        return false;
    }
}