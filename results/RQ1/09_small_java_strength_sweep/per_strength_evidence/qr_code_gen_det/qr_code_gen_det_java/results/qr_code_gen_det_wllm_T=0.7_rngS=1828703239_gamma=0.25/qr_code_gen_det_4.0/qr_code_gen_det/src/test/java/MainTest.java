
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod() {
        // Call the main method and ensure it returns without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertFalse(ascii.isEmpty());
        assertTrue(ascii.length() > 0);
        for (char c : ascii.toCharArray()) {
            assertTrue(c == Renderer.TRUE_CHAR || c == Renderer.FALSE_CHAR || c == Renderer.NEW_LINE_CODE_POINT);
        }
    }

    @Test
    public void testValidateMatrix() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip a data bit in a non-reserved cell
        for (int y = 0; y < Main.ModuleMatrix.MATRIX_SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.MATRIX_SIZE; x++) {
                if (Main.ModuleMatrix.isNotInReservedAreas(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix));
                    // Restore the bit for further tests
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFindersCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a FinderPattern cell
        for (int y : new int[]{0, Main.ModuleMatrix.MATRIX_SIZE - 7}) {
            for (int x : new int[]{0, Main.ModuleMatrix.MATRIX_SIZE - 7}) {
                alterCell(matrix, x + 4, y + 4); // Middle of the finder pattern
                assertFalse(Main.validate(matrix));
                // Restore the bit for further tests
                alterCell(matrix, x + 4, y + 4);
            }
        }
        // Check Bottom-Left FinderPattern
        alterCell(matrix, 4, Main.ModuleMatrix.MATRIX_SIZE - 4); // Middle of the bottom-left finder pattern
        assertFalse(Main.validate(matrix));
    }

    private void alterCell(boolean[][] matrix, int x, int y) {
        // Check the boundaries to ensure we do not go out of the matrix
        if (x >= 0 && x < Main.ModuleMatrix.MATRIX_SIZE && y >= 0 && y < Main.ModuleMatrix.MATRIX_SIZE) {
            matrix[y][x] = !matrix[y][x];
        }
    }
}