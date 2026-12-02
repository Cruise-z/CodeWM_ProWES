import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main does not throw any exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRendering() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, ascii.split("\n").length); // Ensure there are 21 lines
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length()); // Ensure each line has 21 characters
        }
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip one non-reserved bit
        flipNonReservedBit(matrix);
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        // Alter a finder pattern bit
        alterFinderPattern(matrix, 3, 3);
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    private void flipNonReservedBit(boolean[][] matrix) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> order = moduleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        int index = 0;
        while (moduleMatrix.isReservedCell(order.get(index)[0], order.get(index)[1])) {
            index++;
        }
        int[] pos = order.get(index);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];
    }

    private void alterFinderPattern(boolean[][] matrix, int row, int col) {
        for (int i = -3; i <= 3; i++) {
            for (int j = -3; j <= 3; j++) {
                int r = row + i;
                int c = col + j;
                if (r >= 0 && r < matrix.length && c >= 0 && c < matrix[r].length) {
                    matrix[r][c] = !matrix[r][c];
                }
            }
        }
    }
}