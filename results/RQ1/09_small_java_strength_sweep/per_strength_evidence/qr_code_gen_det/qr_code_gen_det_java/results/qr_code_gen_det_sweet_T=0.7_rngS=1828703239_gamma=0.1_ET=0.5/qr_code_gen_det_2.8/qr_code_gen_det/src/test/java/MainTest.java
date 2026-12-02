
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(valid);
        assertEquals(payload, detectedPayload);
        assertFalse(ascii.isEmpty());
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        for (int row = 9; row < 21; row++) { // Skip reserved areas
            for (int col = 9; col < 21; col++) {
                matrix[row][col] = !matrix[row][col];
                boolean valid = Main.validate(matrix);
                Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                assertTrue(valid);
                assertEquals("Invalid matrix", exception.getMessage());
                // Restore the bit to original state for next iteration
                matrix[row][col] = !matrix[row][col];
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                // Top-left finder pattern
                matrix[r][c] = !matrix[r][c];
                boolean valid = Main.validate(matrix);
                Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                assertFalse(valid);
                assertEquals("Invalid matrix", exception.getMessage());
                // Restore the bit to original state for next iteration
                matrix[r][c] = !matrix[r][c];

                // Top-right finder pattern
                matrix[r][21 - 7 + c] = !matrix[r][21 - 7 + c];
                valid = Main.validate(matrix);
                exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                assertFalse(valid);
                assertEquals("Invalid matrix", exception.getMessage());
                // Restore the bit to original state for next iteration
                matrix[r][21 - 7 + c] = !matrix[r][21 - 7 + c];

                // Bottom-left finder pattern
                matrix[21 - 7 + r][c] = !matrix[21 - 7 + r][c];
                valid = Main.validate(matrix);
                exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                assertFalse(valid);
                assertEquals("Invalid matrix", exception.getMessage());
                // Restore the bit to original state for next iteration
                matrix[21 - 7 + r][c] = !matrix[21 - 7 + r][c];
            }
        }
    }
}