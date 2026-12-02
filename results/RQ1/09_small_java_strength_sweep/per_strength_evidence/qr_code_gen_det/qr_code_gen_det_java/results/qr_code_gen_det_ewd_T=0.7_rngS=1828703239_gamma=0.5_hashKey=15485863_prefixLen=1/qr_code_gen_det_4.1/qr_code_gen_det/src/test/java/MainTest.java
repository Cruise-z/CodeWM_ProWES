import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test just ensures that Main.main() runs without throwing any exceptions.
        Assertions.assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String input = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(input);
        Assertions.assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(input, detectedPayload);

        // ASCII Rendering Stability
        String asciiRendering = Main.renderAscii(matrix);
        Assertions.assertNotNull(asciiRendering);
        Assertions.assertEquals(21, asciiRendering.split("\n").length); // 21 rows
        Assertions.assertEquals(21, asciiRendering.split("\n")[0].length()); // 21 columns
        Assertions.assertTrue(asciiRendering.contains("#")); // Contains black cells
        Assertions.assertTrue(asciiRendering.contains(".")); // Contains white cells
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String input = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(input);
        Assertions.assertTrue(Main.validate(matrix));

        // Flip a single data bit in the matrix
        flipRandomDataBit(matrix);

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String input = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(input);
        Assertions.assertTrue(Main.validate(matrix));

        // Alter a single bit in the top-left finder pattern
        int row = 0, col = 0;
        flipBitInFinderPattern(matrix, row, col);

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    private void flipRandomDataBit(boolean[][] matrix) {
        List<int[]> dataOrder = Main.ModuleMatrix.dataCellsOrder(matrix.length);
        int randomIndex = (int) (Math.random() * dataOrder.size());
        int[] pos = dataOrder.get(randomIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];
    }

    private void flipBitInFinderPattern(boolean[][] matrix, int row, int col) {
        int SIZE = Main.FinderPattern.SIZE;
        int centerX = row + SIZE / 2;
        int centerY = col + SIZE / 2;

        int flipX = (int) (Math.random() * SIZE);
        int flipY = (int) (Math.random() * SIZE);

        int targetRow = row + flipX;
        int targetCol = col + flipY;

        // Avoid flipping the center black pixel
        if (!(targetRow == centerX && targetCol == centerY)) {
            matrix[targetRow][targetCol] = !matrix[targetRow][targetCol];
        } else {
            flipBitInFinderPattern(matrix, row, col);
        }
    }
}