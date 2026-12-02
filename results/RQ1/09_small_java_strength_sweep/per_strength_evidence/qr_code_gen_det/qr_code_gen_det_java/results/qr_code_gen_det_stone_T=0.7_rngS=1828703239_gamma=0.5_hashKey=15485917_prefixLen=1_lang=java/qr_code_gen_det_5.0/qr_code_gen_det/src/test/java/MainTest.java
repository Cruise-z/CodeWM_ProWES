import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        Main.main(new String[]{});
        // This is a smoke test to ensure the method runs without errors
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21 * 21, ascii.chars().filter(c -> c == '.' || c == '#').count());
        
        boolean valid = Main.validate(matrix);
        assertTrue(valid, "Matrix failed validation after encoding");
        
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixture, detectedPayload, "Decoded payload does not match expected");
    }

    @Test
    public void testCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip a data bit
        for (int row = 0; row < Main.MATRIX_SIZE; ++row) {
            for (int col = 0; col < Main.MATRIX_SIZE; ++col) {
                if (!Main.isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    break;
                }
            }
        }
        
        assertFalse(Main.validate(matrix), "Matrix failed to detect corruption");
        
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(e.getMessage(), "Expected exception message on corrupted matrix");
    }

    @Test
    public void testFinderCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Alter a finder pattern bit
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix failed to detect corrupted finder pattern");
        
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(e.getMessage(), "Expected exception message on corrupted finder pattern");
    }
    
    private boolean isReserved(int row, int col) {
        return (Math.abs(col - 0) < 8 && Math.abs(row - 0) < 8) ||
               (Math.abs(col - 14) < 8 && Math.abs(row - 0) < 8) ||
               (Math.abs(col - 0) < 8 && Math.abs(row - 14) < 8) ||
               (Math.abs(col - 6) < 3 && row < 8) ||
               (Math.abs(col - 6) < 3 && row > 13) ||
               (Math.abs(col - 0) < 3 && row < 6) ||
               (Math.abs(col - 0) < 3 && row > 15) ||
               (Math.abs(col - 6) < 3 && row > 6 && row < 15) ||
               (Math.abs(col - 6) < 3 && row < 6 && col > 6) ||
               (Math.abs(col - 6) < 3 && row > 15 && col > 6);
    }
}