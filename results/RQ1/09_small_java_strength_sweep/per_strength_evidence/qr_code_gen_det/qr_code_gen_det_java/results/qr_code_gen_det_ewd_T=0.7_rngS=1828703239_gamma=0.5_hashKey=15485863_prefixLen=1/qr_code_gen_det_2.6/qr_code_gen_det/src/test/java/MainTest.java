import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test just ensures that Main.main() runs without throwing any exceptions.
        Main.main(new String[0]);
        Assertions.assertTrue(true, "Main.main() should execute without exceptions.");
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        String asciiRendering = Main.renderAscii(matrix);
        Assertions.assertNotNull(asciiRendering, "Rendered ASCII should not be null.");
        Assertions.assertEquals(21, asciiRendering.split("\n").length, "Rendered ASCII should have 21 rows.");

        boolean isValid = Main.validate(matrix);
        Assertions.assertTrue(isValid, "Encoded matrix should be valid.");

        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(originalPayload, detectedPayload, "Detected payload should match the original payload.");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupt one data bit
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(matrix.length);
        int dataIndex = 0; // First data bit for simplicity
        int row = dataOrder.get(dataIndex)[0];
        int col = dataOrder.get(dataIndex)[1];
        matrix[row][col] = !matrix[row][col];

        boolean isValid = Main.validate(matrix);
        Assertions.assertFalse(isValid, "Corrupted matrix should be invalid.");

        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        Assertions.assertNotNull(exception, "Decoding corrupted matrix should throw IllegalArgumentException.");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupt one cell of the top-left finder pattern
        int row = 0;
        int col = 0;
        matrix[row][col] = !matrix[row][col];

        boolean isValid = Main.validate(matrix);
        Assertions.assertFalse(isValid, "Matrix with corrupted finder pattern should be invalid.");

        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        Assertions.assertNotNull(exception, "Decoding matrix with corrupted finder pattern should throw IllegalArgumentException.");
    }

    // Inner class to access package-private classes from MainTest
    private static final class ModuleMatrix {
        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!FinderPattern.validate(Main.MainMatrix, row, col) && !FinderPattern.quietZoneCells(row, col).isEmpty()) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }

        static boolean[][] MainMatrix = new boolean[21][21];
    }

    // Inner class to access package-private classes from MainTest
    private static final class FinderPattern {
        static boolean validate(boolean[][] m, int row, int col) {
            int[] sizes = {7, 5, 3, 1};
            int[] colors = {true, false, true, false, true}; // Black White Black White Black

            for (int i = 0; i < sizes.length; i++) {
                int half = sizes[i] / 2;
                for (int r = -half; r <= half; r++) {
                    for (int c = -half; c <= half; c++) {
                        int rowIdx = row + r;
                        int colIdx = col + c;
                        if (rowIdx >= 0 && rowIdx < 21 && colIdx >= 0 && colIdx < 21) {
                            if (m[rowIdx][colIdx] != colors[i]) {
                                return false;
                            }
                        }
                    }
                }
            }
            return true;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = -8; r <= 8; r++) {
                for (int c = -8; c <= 8; c++) {
                    int rowIdx = row + r;
                    int colIdx = col + c;
                    if ((Math.abs(r) > 7 || Math.abs(c) > 7) && rowIdx >= 0 && rowIdx < 21 && colIdx >= 0 && colIdx < 21) {
                        cells.add(new int[]{rowIdx, colIdx});
                    }
                }
            }
            return cells;
        }
    }

    // Import ArrayList for List
    import java.util.ArrayList;
    import java.util.List;
}