import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Smoke test to ensure Main.main runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String rendered = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        assertFalse(rendered.isEmpty());
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a data bit
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                if (!matrix[r][c]) {
                    matrix[r][c] = true;
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Revert change for next iteration
                    matrix[r][c] = false;
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell
        int[][] corners = {{0, 0}, {0, 14}, {14, 0}};
        for (int[] corner : corners) {
            int row = corner[0];
            int col = corner[1];
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                        matrix[r][c] = !matrix[r][c];
                        assertFalse(Main.validate(matrix));
                        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                        // Revert change for next iteration
                        matrix[r][c] = !matrix[r][c];
                    }
                }
            }
        }
    }
}