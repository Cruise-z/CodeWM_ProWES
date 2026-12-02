import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Test that Main.main completes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Encoded and detected payload should match");
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(421, ascii.length(), "ASCII rendering should have 421 characters (21 lines of 21 characters + newline)");
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Matrix should be valid");

        // Flip a data bit to corrupt the matrix
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix), "Corrupted matrix should be invalid");
                    // Revert the change for next iteration
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding a matrix with corrupted finder pattern should throw an exception");

        // Revert the change
        matrix[0][0] = !matrix[0][0];

        // Alter a cell in the top-right finder pattern
        matrix[0][20] = !matrix[0][20];
        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding a matrix with corrupted finder pattern should throw an exception");

        // Revert the change
        matrix[0][20] = !matrix[0][20];

        // Alter a cell in the bottom-left finder pattern
        matrix[20][0] = !matrix[20][0];
        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding a matrix with corrupted finder pattern should throw an exception");
    }

    private boolean isReservedCell(int row, int col) {
        return (row >= 0 && row < 8 && col >= 0 && col < 8) || // Top-left
               (row >= 0 && row < 8 && col >= 13 && col < 21) || // Top-right
               (row >= 13 && row < 21 && col >= 0 && col < 8);   // Bottom-left
    }
}