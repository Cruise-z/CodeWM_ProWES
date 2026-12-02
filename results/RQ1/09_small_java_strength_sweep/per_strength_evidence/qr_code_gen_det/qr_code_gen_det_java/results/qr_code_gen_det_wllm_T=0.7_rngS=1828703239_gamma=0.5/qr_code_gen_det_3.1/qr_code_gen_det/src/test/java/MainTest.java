
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Call the main method which should run without any exceptions or side effects
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);

        // Verify the matrix dimensions
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Verify the matrix can be rendered to ASCII
        assertNotNull(renderedMatrix);

        // Validate the matrix
        assertTrue(Main.validate(matrix));

        // Detect payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit to simulate corruption
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                if (!isFinderOrReserved(r, c)) {
                    matrix[r][c] = !matrix[r][c];
                    break;
                }
            }
        }

        // Validate the corrupted matrix
        assertFalse(Main.validate(matrix));

        // Attempt to detect payload
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                if (r == 0 || r == 6 || c == 0 || c == 6) {
                    matrix[r][c] = !matrix[r][c];
                    break;
                }
            }
        }

        // Validate the corrupted matrix
        assertFalse(Main.validate(matrix));

        // Attempt to detect payload
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    private boolean isFinderOrReserved(int row, int col) {
        for (int[] corner : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            if (Math.abs(row - corner[0]) <= 2 && Math.abs(col - corner[1]) <= 2) {
                return true;
            }
        }
        return false;
    }
}