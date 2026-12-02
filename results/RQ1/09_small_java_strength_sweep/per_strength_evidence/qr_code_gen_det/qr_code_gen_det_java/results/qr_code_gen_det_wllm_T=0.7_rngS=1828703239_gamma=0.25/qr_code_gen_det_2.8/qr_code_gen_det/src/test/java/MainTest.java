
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

        assertNotNull(ascii);
        assertEquals(21 * (21 + 1), ascii.length()); // 21 lines with newline characters
        assertFalse(matrix[0][0]); // Top-left finder pattern corner should be black
        assertFalse(matrix[0][20]); // Top-right finder pattern corner should be black
        assertFalse(matrix[20][0]); // Bottom-left finder pattern corner should be black
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip a data bit to invalidate the matrix
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix));
                    // Restore the bit for further tests
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        // Flip a data bit to cause detection failure
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                        Main.detectPayload(matrix);
                    });
                    assertNotNull(exception.getMessage());
                    // Restore the bit for further tests
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one cell in each finder pattern
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                corruptFinderPatternCell(matrix, y, x);
                Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                    Main.validate(matrix);
                });
                assertNotNull(exception.getMessage());
                // Restore the matrix for further tests
                matrix = Main.encodeToMatrix(payload);
            }
        }
        corruptFinderPatternCell(matrix, 14, 0);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.validate(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    private boolean isReservedCell(int row, int col) {
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                if (Math.abs(row - y) < 8 && Math.abs(col - x) < 8) {
                    return true;
                }
            }
        }
        return false;
    }

    private void corruptFinderPatternCell(boolean[][] matrix, int row, int col) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                int ry = row + y;
                int rx = col + x;
                if (ry >= 0 && ry < 21 && rx >= 0 && rx < 21) {
                    matrix[ry][rx] = !matrix[ry][rx];
                    return;
                }
            }
        }
    }
}