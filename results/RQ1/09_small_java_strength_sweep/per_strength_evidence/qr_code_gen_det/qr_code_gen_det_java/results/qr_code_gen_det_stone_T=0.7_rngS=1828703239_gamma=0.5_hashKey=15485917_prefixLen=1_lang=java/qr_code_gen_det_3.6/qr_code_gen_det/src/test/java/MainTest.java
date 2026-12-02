import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        Main.main(new String[]{});
        // This is a smoke test to ensure main runs without throwing exceptions
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(ascii.lines().count(), 21L, "ASCII rendering must have 21 lines for a 21x21 matrix");
        assertTrue(valid, "Encoded matrix must be valid");
        assertEquals(fixture, detectedPayload, "Decoded payload must match original text");
    }

    @Test
    public void testCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip a data bit
        for (int row = 0; row < 21; row++) {
            for (int col = 0; col < 21; col++) {
                if (!ModuleMatrix.isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    assertThrows(IllegalArgumentException.class, () -> {
                        Main.detectPayload(matrix);
                    }, "Matrix with flipped data bit should be invalid and throw");
                    assertThrows(AssertionError.class, () -> {
                        assertTrue(Main.validate(matrix));
                    }, "Matrix with flipped data bit should be invalid and throw");
                    // Revert change for other tests
                    matrix[row][col] = !matrix[row][col];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        FinderPattern fp = new FinderPattern();
        for (int i = 0; i < 3; i++) {
            int row = ModuleMatrix.FINDERS[i * 2];
            int col = ModuleMatrix.FINDERS[i * 2 + 1];
            for (int r = 0; r < FinderPattern.TEMPLATE_SIZE; r++) {
                for (int c = 0; c < FinderPattern.TEMPLATE_SIZE; c++) {
                    if (fp.validate(matrix, row, col)) {
                        matrix[row + r][col + c] = !matrix[row + r][col + c];
                        assertThrows(IllegalArgumentException.class, () -> {
                            Main.detectPayload(matrix);
                        }, "Matrix with corrupted finder pattern should be invalid and throw");
                        assertThrows(AssertionError.class, () -> {
                            assertTrue(Main.validate(matrix));
                        }, "Matrix with corrupted finder pattern should be invalid and throw");
                    }
                    // Revert change for other tests
                    matrix[row + r][col + c] = !matrix[row + r][col + c];
                }
            }
        }
    }
}