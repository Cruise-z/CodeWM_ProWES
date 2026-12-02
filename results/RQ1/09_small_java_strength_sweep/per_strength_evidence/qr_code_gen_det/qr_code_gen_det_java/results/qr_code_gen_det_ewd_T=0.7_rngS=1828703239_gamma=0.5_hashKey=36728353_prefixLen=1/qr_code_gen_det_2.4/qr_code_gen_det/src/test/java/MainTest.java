import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMainSmoke() {
        // Smoke test to ensure main does not throw any exceptions
        Main.main(new String[0]);
    }

    @Test
    void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip one data bit in the matrix
        int size = Main.MATRIX_SIZE;
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!new ModuleMatrix().isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    assertFalse(Main.validate(matrix));
                    try {
                        Main.detectPayload(matrix);
                        fail("Expected IllegalArgumentException for corrupt matrix");
                    } catch (IllegalArgumentException e) {
                        // Expected exception
                    }
                    // Revert the change for the next iteration
                    matrix[row][col] = !matrix[row][col];
                }
            }
        }
    }

    @Test
    void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Corrupt one cell in the top-left finder pattern
        int size = Main.MATRIX_SIZE;
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                matrix[row][col] = !matrix[row][col];
                assertFalse(Main.validate(matrix));
                try {
                    Main.detectPayload(matrix);
                    fail("Expected IllegalArgumentException for corrupt matrix");
                } catch (IllegalArgumentException e) {
                    // Expected exception
                }
                // Revert the change for the next iteration
                matrix[row][col] = !matrix[row][col];
            }
        }
    }

    private static class ModuleMatrix extends Main.ModuleMatrix {}
}