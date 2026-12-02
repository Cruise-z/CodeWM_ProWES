import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test ensures that Main.main() runs without throwing any exceptions.
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, ascii.split("\n").length);
        assertEquals(21 * 21, ascii.replace("\n", "").length());
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (not in finder patterns or quiet zones)
        for (int row = 7; row < 14; row++) {
            for (int col = 7; col < 14; col++) {
                if (!ModuleMatrix.isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit to continue testing other cells
                    matrix[row][col] = !matrix[row][col];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one cell in the top-left finder pattern
        matrix[3][3] = !matrix[3][3];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        // Restore the cell
        matrix[3][3] = !matrix[3][3];

        // Alter one cell in the top-right finder pattern
        matrix[3][17] = !matrix[3][17];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        // Restore the cell
        matrix[3][17] = !matrix[3][17];

        // Alter one cell in the bottom-left finder pattern
        matrix[17][3] = !matrix[17][3];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}