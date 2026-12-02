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
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length, "Matrix height must be 21");
        for (boolean[] row : matrix) {
            assertEquals(21, row.length, "Matrix width must be 21");
        }
        assertTrue(isValid, "Matrix must be valid after encoding");
        assertEquals(fixture, detectedPayload, "Detected payload must match the original payload");
    }

    @Test
    public void testDataCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        // Flip one data bit (avoiding reserved cells)
        for (int row = 0; row < 21; row++) {
            for (int col = 0; col < 21; col++) {
                if (!isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    assertFalse(Main.validate(matrix), "Matrix must be invalid after data corruption");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Payload detection must fail on corrupted matrix");
                    // Revert the change for the next iteration
                    matrix[row][col] = !matrix[row][col];
                }
            }
        }
    }

    @Test
    public void testFinderCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        // Alter a finder pattern cell
        for (int row : new int[]{0, 0, 0, 0, 0, 0, 0, 14, 14, 14, 14, 14, 14, 14}) {
            for (int col : new int[]{0, 1, 2, 3, 4, 5, 6, 0, 1, 2, 3, 4, 5, 6}) {
                matrix[row][col] = !matrix[row][col];
                assertFalse(Main.validate(matrix), "Matrix must be invalid after finder pattern corruption");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Payload detection must fail on corrupted matrix");
                // Revert the change for the next iteration
                matrix[row][col] = !matrix[row][col];
            }
        }
    }

    private boolean isReserved(int row, int col) {
        // Reserved cells for finder patterns and quiet zones
        return (row < 7 && col < 7) || (row < 7 && col > 13) || (row > 13 && col < 7);
    }
}