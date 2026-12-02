
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and verify it completes without exceptions
        Main.main(new String[] {});
        // No assertions needed as the main method itself has assertions for validation and detection
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);

        // Verify the matrix dimensions
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Verify the rendering is correct
        assertNotNull(renderedMatrix);
        assertEquals(21, renderedMatrix.split("\n").length);

        // Verify the matrix can be validated correctly
        assertTrue(Main.validate(matrix));

        // Verify the payload can be detected correctly
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one data bit
        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[y].length; x++) {
                if (!isReserved(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        // Verify validation fails due to corruption
        assertFalse(Main.validate(matrix));

        // Verify detection throws exception due to corruption
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one bit in a finder pattern
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                if (x < 9 && y < 9) matrix[y][x] = !matrix[y][x]; // Top-left
                if (x < 9 && y > 11) matrix[y][x] = !matrix[y][x]; // Bottom-left
                if (x > 11 && y < 9) matrix[y][x] = !matrix[y][x]; // Top-right
            }
        }

        // Verify validation fails due to corruption
        assertFalse(Main.validate(matrix));

        // Verify detection throws exception due to corruption
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    private boolean isReserved(int x, int y) {
        // Check for finder patterns and quiet zones
        return withinFinderPattern(x, y, 0, 0) || withinFinderPattern(x, y, 0, 14) || withinFinderPattern(x, y, 14, 0);
    }

    private boolean withinFinderPattern(int x, int y, int cx, int cy) {
        return Math.abs(x - cx) <= 9 && Math.abs(y - cy) <= 9;
    }
}