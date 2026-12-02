
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and ensure it returns without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        // Validate the matrix
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Check dimensions
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
        }

        // Check basic content
        assertTrue(ascii.contains("#"));
        assertTrue(ascii.contains("."));
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit for next iteration
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        for (int y = -1; y <= 7; y++) {
            for (int x = -1; x <= 7; x++) {
                if ((y >= 0 && y < 7) && (x >= 0 && x < 7)) {
                    matrix[y][x] = !matrix[y][x];
                    assertThrows(IllegalArgumentException.class, () -> Main.validate(matrix));
                    // Restore the bit for next iteration
                    matrix[y][x] = !matrix[y][x];
                }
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