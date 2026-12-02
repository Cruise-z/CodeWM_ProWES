import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with no arguments
        Main.main(new String[]{});
        // No assertions needed since main is supposed to run without exceptions or IO side effects
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testValidateWithValidMatrix() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testValidateWithInvalidDataBit() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit to introduce corruption
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!ModuleMatrix.isReserved(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Revert the change to test other bits
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testValidateWithFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a finder pattern
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Revert the change to test other cells
                matrix[i][j] = !matrix[i][j];
            }
        }
    }

    private static class ModuleMatrix {
        private static final int MATRIX_SIZE = 21;

        public static boolean isReserved(int row, int col) {
            return (row < 7 && col < 7) || (row < 7 && col >= MATRIX_SIZE - 7) || (row >= MATRIX_SIZE - 7 && col < 7);
        }
    }
}