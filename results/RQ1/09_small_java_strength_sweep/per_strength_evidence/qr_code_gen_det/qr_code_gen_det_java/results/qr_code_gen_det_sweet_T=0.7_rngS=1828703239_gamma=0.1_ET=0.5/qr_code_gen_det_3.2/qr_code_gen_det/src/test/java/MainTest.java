
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Ensures that the main method runs without exceptions or side effects
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTripEncodingDecoding() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one non-reserved data bit
        for (int r = 0; r < 21; r++) {
            for (int c = 0; c < 21; c++) {
                if (!ModuleMatrix.isReserved(r, c)) {
                    matrix[r][c] = !matrix[r][c];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit for the next iteration
                    matrix[r][c] = !matrix[r][c];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell (top-left)
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                matrix[r][c] = !matrix[r][c];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit for the next iteration
                matrix[r][c] = !matrix[r][c];
            }
        }

        // Alter a finder pattern cell (top-right)
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                matrix[r][matrix.length - 7 + c] = !matrix[r][matrix.length - 7 + c];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit for the next iteration
                matrix[r][matrix.length - 7 + c] = !matrix[r][matrix.length - 7 + c];
            }
        }

        // Alter a finder pattern cell (bottom-left)
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                matrix[matrix.length - 7 + r][c] = !matrix[matrix.length - 7 + r][c];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit for the next iteration
                matrix[matrix.length - 7 + r][c] = !matrix[matrix.length - 7 + r][c];
            }
        }
    }

    private static class ModuleMatrix {
        private static boolean isReserved(int row, int col) {
            return (row < 9 && col < 9) || (row < 9 && col >= (21 - 9)) || (row >= (21 - 9) && col < 9);
        }
    }
}