import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main completes without exceptions or side effects.
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String rendered = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length, "Matrix height is incorrect");
        for (boolean[] row : matrix) {
            assertEquals(21, row.length, "Matrix width is incorrect");
        }
        assertNotNull(rendered, "Rendered ASCII output is null");
        assertEquals(421, rendered.length(), "Rendered ASCII output length is incorrect");  // 21 lines * 21 characters + 20 newlines
        assertTrue(isValid, "Matrix is not valid after encoding");
        assertEquals(payload, detectedPayload, "Decoded payload does not match original");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!(isInFinderZone(i, j) || isQuietZone(i, j))) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix), "Matrix is still valid after data bit flip");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding did not fail after data bit flip");
                    matrix[i][j] = !matrix[i][j];  // Flip back to original
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a cell in the top-left finder pattern
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix), "Matrix is still valid after finder pattern corruption");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding did not fail after finder pattern corruption");
                matrix[i][j] = !matrix[i][j];  // Flip back to original
            }
        }
    }

    private boolean isInFinderZone(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col >= 14) || (row >= 14 && col < 7);
    }

    private boolean isQuietZone(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col >= 15) || (row >= 15 && col < 8);
    }
}