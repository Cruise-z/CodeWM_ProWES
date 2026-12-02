import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String asciiRender = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length, "Matrix height must be 21");
        for (boolean[] row : matrix) {
            assertEquals(21, row.length, "Matrix width must be 21");
        }
        assertNotNull(asciiRender, "ASCII render must not be null");
        assertTrue(valid, "Matrix must be valid after encoding");
        assertEquals(fixture, detectedPayload, "Decoded payload must match original");
    }

    @Test
    public void testCorruptionRejection_DataCell() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip a data bit (not part of finder pattern or quiet zone)
        for (int row = 0; row < 21; row++) {
            for (int col = 0; col < 21; col++) {
                if (!isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    assertThrows(IllegalArgumentException.class, () -> {
                        Main.detectPayload(matrix);
                    }, "Should fail validation after corrupting a data bit");
                    // Revert change for subsequent checks
                    matrix[row][col] = !matrix[row][col];
                }
            }
        }
    }

    @Test
    public void testFinderCorruption_Rejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Alter a cell in the top-left finder pattern
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                matrix[row][col] = !matrix[row][col];
                assertFalse(Main.validate(matrix), "Matrix should be invalid after altering a finder pattern cell");
                // Revert change for subsequent checks
                matrix[row][col] = !matrix[row][col];
            }
        }

        // Alter a cell in the top-right finder pattern
        for (int row = 0; row < 7; row++) {
            for (int col = 14; col < 21; col++) {
                matrix[row][col] = !matrix[row][col];
                assertFalse(Main.validate(matrix), "Matrix should be invalid after altering a finder pattern cell");
                // Revert change for subsequent checks
                matrix[row][col] = !matrix[row][col];
            }
        }

        // Alter a cell in the bottom-left finder pattern
        for (int row = 14; row < 21; row++) {
            for (int col = 0; col < 7; col++) {
                matrix[row][col] = !matrix[row][col];
                assertFalse(Main.validate(matrix), "Matrix should be invalid after altering a finder pattern cell");
                // Revert change for subsequent checks
                matrix[row][col] = !matrix[row][col];
            }
        }
    }

    private boolean isReserved(int row, int col) {
        // Check if the cell is part of a finder pattern or its quiet zone
        return Main.ModuleMatrix.isReserved(row, col);
    }
}