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
                     "#....#.......#.......####\n" +
                     "#####.......#####.......#\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "........................#", ascii);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Flip it back to original state
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in one of the finder patterns
        for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            int row = pos[0];
            int col = pos[1];
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (matrix[row + i][col + j] == true) {
                        matrix[row + i][col + j] = false;
                        assertFalse(Main.validate(matrix));
                        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                        // Flip it back to original state
                        matrix[row + i][col + j] = true;
                    }
                }
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col >= 14) || (row >= 14 && col < 8);
    }
}