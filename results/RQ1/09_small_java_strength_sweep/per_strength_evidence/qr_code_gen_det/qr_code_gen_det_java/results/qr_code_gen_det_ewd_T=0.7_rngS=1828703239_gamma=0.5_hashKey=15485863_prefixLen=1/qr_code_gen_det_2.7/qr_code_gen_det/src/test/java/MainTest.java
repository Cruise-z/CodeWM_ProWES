import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test just ensures that Main.main() runs without throwing any exceptions.
        Assertions.assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));

        // Flip a single data bit to introduce corruption
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(matrix.length);
        int dataIndex = dataOrder.size() / 2;  // Choose middle data cell
        int[] pos = dataOrder.get(dataIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));

        // Alter one cell in the top-left finder pattern to introduce corruption
        int row = 0, col = 0;  // Top-left finder pattern
        int[][] pattern = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
        };
        int corruptionRow = row + 1, corruptionCol = col + 1;
        matrix[corruptionRow][corruptionCol] = (pattern[1][1] == 0);  // Flip bit in the center of the top-left finder pattern

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    // Nested class to access package-private methods in Main
    private static final class ModuleMatrix {
        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReserved(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        private static boolean isReserved(int r, int c) {
            int size = 7 + 2 * 2;  // Finder size + quiet zone
            return (r < size && c < size) ||  // Top-left
                   (r < size && c > r - size && c < size - 7 + r) ||  // Top-right
                   (r > r - size && c < size - 7 + r);  // Bottom-left
        }
    }
}