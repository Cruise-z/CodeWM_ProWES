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

        // ASCII Rendering Stability
        String asciiRendering = Main.renderAscii(matrix);
        Assertions.assertNotNull(asciiRendering);
        Assertions.assertEquals(21, asciiRendering.split("\n").length); // 21 lines for a 21x21 matrix
        Assertions.assertTrue(asciiRendering.contains("#")); // Contains black cells
        Assertions.assertTrue(asciiRendering.contains(".")); // Contains white cells
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));

        // Intentionally flipping a data bit to introduce corruption.
        int[] dataOrder = ModuleMatrix.dataCellsOrder(matrix.length).get(1); // Get second data cell position
        int row = dataOrder[0];
        int col = dataOrder[1];
        matrix[row][col] = !matrix[row][col];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));

        // Intentionally flipping a finder bit to introduce corruption.
        int row = 0, col = 0; // Top-left finder pattern center
        int offset = 1; // Modify the center cell of the finder pattern
        matrix[row + offset][col + offset] = !matrix[row + offset][col + offset];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    static class ModuleMatrix {
        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }

        static boolean isReserved(int row, int col) {
            int[] finders = {0, 7, 14};
            for (int fy : finders) {
                for (int fx : finders) {
                    if (Math.abs(fy - row) <= 7 && Math.abs(fx - col) <= 7) {
                        return true;
                    }
                }
            }
            return false;
        }
    }
}