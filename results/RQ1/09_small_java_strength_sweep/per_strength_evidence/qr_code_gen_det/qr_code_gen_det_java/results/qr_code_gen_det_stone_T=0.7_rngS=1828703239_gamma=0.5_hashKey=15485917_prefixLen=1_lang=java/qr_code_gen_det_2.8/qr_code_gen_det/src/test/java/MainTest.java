import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main does not produce any side effects or output, we just check for normal completion
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length);  // Check ASCII rendering dimensions
        assertTrue(valid, "Matrix should be valid after encoding");
        assertEquals(fixture, detectedPayload, "Decoded payload should match the original");
    }

    @Test
    public void testCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Flip one non-reserved data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertFalse(Main.validate(matrix), "Matrix should be invalid after corrupting a data bit");
                    return;  // Exit after corrupting one bit and testing
                }
            }
        }
        fail("No data bit found to corrupt in the matrix");
    }

    @Test
    public void testFinderCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Alter a finder pattern cell
        for (int pos : Main.ModuleMatrix.FINDER_POSITIONS) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (pos + i >= 0 && pos + i < 21 && pos + j >= 0 && pos + j < 21) {
                        matrix[pos + i][pos + j] = !matrix[pos + i][pos + j];
                        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                        assertFalse(Main.validate(matrix), "Matrix should be invalid after corrupting a finder pattern");
                        return;  // Exit after corrupting one finder cell and testing
                    }
                }
            }
        }
        fail("No finder pattern cell found to corrupt in the matrix");
    }

    private boolean isReservedCell(int row, int col) {
        for (int pos : Main.ModuleMatrix.FINDER_POSITIONS) {
            if ((Math.abs(row - pos) <= 7 && Math.abs(col - pos) <= 7) ||
                (Math.abs(row - (pos + 14)) <= 7 && col == pos) ||
                (Math.abs(col - (pos + 14)) <= 7 && row == pos)) {
                return true;
            }
        }
        return false;
    }
}