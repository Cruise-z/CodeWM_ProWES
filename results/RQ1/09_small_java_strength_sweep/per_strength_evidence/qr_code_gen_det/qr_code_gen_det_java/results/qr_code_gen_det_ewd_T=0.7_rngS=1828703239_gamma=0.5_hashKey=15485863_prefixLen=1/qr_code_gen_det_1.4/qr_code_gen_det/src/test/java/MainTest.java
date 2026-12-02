import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Test that Main.main() runs without throwing any exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertFalse(ascii.isEmpty());
        assertEquals(21, ascii.split("\n").length);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip a non-reserved data bit
        int size = matrix.length;
        int[][] reserved = {
            {0, 0, 7, 7},  // Top-left finder pattern
            {0, 14, 7, 7}, // Top-right finder pattern
            {14, 0, 7, 7}  // Bottom-left finder pattern
        };

        int flippedRow = -1;
        int flippedCol = -1;
        found:
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                boolean isReserved = false;
                for (int[] res : reserved) {
                    if (r >= res[0] && r < res[0] + res[2] && c >= res[1] && c < res[1] + res[3]) {
                        isReserved = true;
                        break;
                    }
                }
                if (!isReserved) {
                    flippedRow = r;
                    flippedCol = c;
                    break found;
                }
            }
        }

        if (flippedRow != -1 && flippedCol != -1) {
            matrix[flippedRow][flippedCol] = !matrix[flippedRow][flippedCol];
            assertFalse(Main.validate(matrix));
            assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        } else {
            fail("Failed to find a non-reserved cell to corrupt.");
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Alter a finder pattern cell
        int row = 0;
        int col = 0;
        int[][] pattern = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
        };

        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                if (pattern[r][c] == 1) {
                    matrix[row + r][col + c] = false;
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the cell
                    matrix[row + r][col + c] = true;
                }
            }
        }
    }
}