import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main runs without throwing any exceptions.
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a non-reserved data bit to introduce corruption
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                if (!ModuleMatrix.isReserved(r, c)) {
                    matrix[r][c] = !matrix[r][c];
                    assertFalse(Main.validate(matrix));
                    Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertNotNull(exception.getMessage());
                    // Restore the bit to original state
                    matrix[r][c] = !matrix[r][c];
                    break;
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell to introduce corruption
        int row = 0;
        int col = 0;
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if (matrix[r][c]) {
                    matrix[r][c] = false;
                    assertFalse(Main.validate(matrix));
                    Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertNotNull(exception.getMessage());
                    // Restore the cell to original state
                    matrix[r][c] = true;
                    break;
                }
            }
        }
    }
}