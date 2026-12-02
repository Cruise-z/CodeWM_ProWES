import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // No assertion needed as the method should not throw exceptions
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        assertTrue(isValid, "Matrix validation failed");
        assertEquals(payload, detectedPayload, "Decoded payload mismatch");
    }

    @Test
    public void testCorruptionRejectionDataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one non-reserved data bit
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!((i < 7 && j < 7) || (i < 7 && j >= 14) || (i >= 14 && j < 7))) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix), "Matrix validation should fail due to flipped bit");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    return; // Only need to flip one bit to test
                }
            }
        }
        fail("Failed to find a data cell to flip");
    }

    @Test
    public void testCorruptionRejectionFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter a cell in one of the finder patterns
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (!((i == 3 && j == 3) || (i == 0 && j == 0) || (i == 0 && j == 6) || (i == 6 && j == 0))) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix), "Matrix validation should fail due to altered finder pattern");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    return; // Only need to alter one cell to test
                }
            }
        }
        fail("Failed to find a cell in a finder pattern to alter");
    }
}