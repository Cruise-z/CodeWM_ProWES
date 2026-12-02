import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
        // No assertion needed as main is deterministic and side-effect-free
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Validate the matrix
        Assertions.assertTrue(Main.validate(matrix));

        // Detect the payload
        String detectedPayload = Main.detectPayload(matrix);

        // Assert that the detected payload matches the original payload
        Assertions.assertEquals(originalPayload, detectedPayload);

        // Render ASCII and check dimensions and characters
        String ascii = Main.renderAscii(matrix);
        Assertions.assertEquals(21, ascii.split("\n").length);
        Assertions.assertTrue(ascii.matches("[.#\\n]+"));
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Introduce a corruption by flipping a data bit
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(matrix.length);
        int dataBitIndex = dataOrder.size() / 2;  // Flip a bit in the middle
        int[] pos = dataOrder.get(dataBitIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];

        // Validate the corrupted matrix
        Assertions.assertFalse(Main.validate(matrix));

        // Attempt to detect payload from corrupted matrix
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        // Assert that the exception message indicates invalid matrix
        Assertions.assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Introduce corruption by altering a finder pattern cell
        int row = 0;
        int col = 0;
        matrix[row][col] = !matrix[row][col];

        // Validate the corrupted matrix
        Assertions.assertFalse(Main.validate(matrix));

        // Attempt to detect payload from corrupted matrix
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        // Assert that the exception message indicates invalid matrix
        Assertions.assertEquals("Invalid matrix", exception.getMessage());
    }

    // Helper class to access package-private methods
    private static class ModuleMatrix {
        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!FinderPattern.isReserved(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        private static class FinderPattern {
            static boolean isReserved(int row, int col) {
                return isWithinFinder(row, col, 0, 0) ||
                       isWithinFinder(row, col, 0, 14) ||
                       isWithinFinder(row, col, 14, 0);
            }

            private static boolean isWithinFinder(int row, int col, int baseRow, int baseCol) {
                final int SIZE = 7;
                final int QUIET_ZONE = 1;
                return row >= baseRow - QUIET_ZONE && row < baseRow + SIZE + QUIET_ZONE &&
                       col >= baseCol - QUIET_ZONE && col < baseCol + SIZE + QUIET_ZONE;
            }
        }
    }
}