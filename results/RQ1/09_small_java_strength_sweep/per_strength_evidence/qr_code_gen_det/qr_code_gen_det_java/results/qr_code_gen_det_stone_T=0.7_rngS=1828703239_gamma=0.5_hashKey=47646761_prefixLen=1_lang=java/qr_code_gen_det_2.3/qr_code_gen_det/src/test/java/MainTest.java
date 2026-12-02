import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Run the main method to ensure it completes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals("#######.....#####..........\n" +
                     "#....#....#.......#......#\n" +
                     "#####.....#.......#......#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#####...................#\n" +
                     "#....#..................#\n" +
                     "#####.............#####..\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "#####.............#####..\n" +
                     "#....#..................#\n" +
                     "#####.............#####..\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "#####.....#.......#......#\n" +
                     "#....#....#.......#......#\n" +
                     "#####.....#####..........", ascii);
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Flip the bit back to original
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Flip the bit back to original
                matrix[i][j] = !matrix[i][j];
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 8 && col < 8) || // Top-left
               (row < 8 && col >= 14) || // Top-right
               (row >= 14 && col < 8);   // Bottom-left
    }
}