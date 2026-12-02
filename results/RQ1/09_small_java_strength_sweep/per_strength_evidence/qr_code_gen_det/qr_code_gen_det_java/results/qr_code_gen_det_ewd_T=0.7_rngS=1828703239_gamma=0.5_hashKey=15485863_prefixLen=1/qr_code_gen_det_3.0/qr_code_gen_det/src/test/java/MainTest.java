import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test just ensures that Main.main() runs without throwing any exceptions.
        Assertions.assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(payload, detectedPayload);

        String asciiRendering = Main.renderAscii(matrix);
        Assertions.assertNotNull(asciiRendering);
        Assertions.assertEquals(21, asciiRendering.split("\n").length);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));

        // Introduce a single bit error in the matrix.
        flipRandomDataBit(matrix);

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));

        // Introduce an error in the top-left finder pattern.
        flipRandomFinderBit(matrix, 0, 0, FinderPattern.SIZE);

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    private void flipRandomDataBit(boolean[][] matrix) {
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(matrix.length);
        int randomIndex = (int) (Math.random() * dataOrder.size());
        int[] pos = dataOrder.get(randomIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];
    }

    private void flipRandomFinderBit(boolean[][] matrix, int row, int col, int size) {
        int randomRowOffset = (int) (Math.random() * size);
        int randomColOffset = (int) (Math.random() * size);
        matrix[row + randomRowOffset][col + randomColOffset] = !matrix[row + randomRowOffset][col + randomColOffset];
    }

    static class ModuleMatrix {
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

    static class FinderPattern {
        static final int SIZE = 7;
    }
}