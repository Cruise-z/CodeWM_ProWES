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
                     "######....#.......#......#\n" +
                     "#........#.......#......#\n" +
                     "#........#####..........\n" +
                     "#........................\n" +
                     "#........................\n" +
                     "#...........#...........\n" +
                     "#...........#...........\n" +
                     "#...........#...........\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "#####.........#.........#\n" +
                     "#....#.......#.......#.#\n" +
                     "######.......#.......###\n" +
                     "#............#.........#\n" +
                     "#............#.........#\n" +
                     "........................#\n" +
                     "........................#\n", ascii);
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertFalse(Main.validate(matrix));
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

        // Corrupt the top-left finder pattern
        for (int dy = 0; dy < 7; dy++) {
            for (int dx = 0; dx < 7; dx++) {
                matrix[dy][dx] = !matrix[dy][dx];
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                assertFalse(Main.validate(matrix));
                // Flip the bit back to original
                matrix[dy][dx] = !matrix[dy][dx];
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 8 && col < 8) ||
               (row < 8 && col >= 13) ||
               (row >= 13 && col < 8);
    }
}