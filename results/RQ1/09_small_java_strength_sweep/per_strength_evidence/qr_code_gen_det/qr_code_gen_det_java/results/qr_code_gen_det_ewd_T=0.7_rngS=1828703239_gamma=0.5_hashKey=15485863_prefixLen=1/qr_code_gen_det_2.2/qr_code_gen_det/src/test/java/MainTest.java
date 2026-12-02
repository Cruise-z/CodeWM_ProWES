import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test just ensures that Main.main() runs without throwing any exceptions
        Assertions.assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedAscii = Main.renderAscii(matrix);
        Assertions.assertNotNull(renderedAscii);
        Assertions.assertEquals(21 * 21 + 20, renderedAscii.length()); // 21 lines + 20 \n characters

        boolean isValid = Main.validate(matrix);
        Assertions.assertTrue(isValid);

        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a random data bit (not in finder patterns or quiet zones)
        ModuleMatrix.DataCellIterator iterator = new ModuleMatrix.DataCellIterator(21);
        int dataCellIndex = 0;
        while (iterator.hasNext()) {
            int[] coord = iterator.next();
            // Skip the first 16 bits (8 for header, 8 for checksum)
            if (dataCellIndex >= 16) {
                matrix[coord[0]][coord[1]] = !matrix[coord[0]][coord[1]];
                break;
            }
            dataCellIndex++;
        }

        boolean isValid = Main.validate(matrix);
        Assertions.assertFalse(isValid);

        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        Assertions.assertTrue(exception.getMessage().contains("Invalid matrix"));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter one cell in the top-left finder pattern
        matrix[2][2] = !matrix[2][2];

        boolean isValid = Main.validate(matrix);
        Assertions.assertFalse(isValid);

        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        Assertions.assertTrue(exception.getMessage().contains("Invalid matrix"));
    }

    // Nested class to iterate through data cells, avoiding reserved cells
    private static class ModuleMatrix {
        static class DataCellIterator {
            private final int matrixSize;
            private int row, col;
            private int dataIndex;

            DataCellIterator(int matrixSize) {
                this.matrixSize = matrixSize;
                this.row = 0;
                this.col = -1;
                this.dataIndex = -1;
                moveToNextDataCell();
            }

            public boolean hasNext() {
                return row < matrixSize;
            }

            public int[] next() {
                int[] result = {row, col};
                moveToNextDataCell();
                return result;
            }

            private void moveToNextDataCell() {
                do {
                    col++;
                    if (col >= matrixSize) {
                        row++;
                        col = 0;
                    }
                    dataIndex++;
                } while (row < matrixSize && isReserved(row, col));
            }

            private boolean isReserved(int row, int col) {
                return (row < 7 && col < 7) || // Top-left finder
                       (row < 7 && col > 13) || // Top-right finder
                       (row > 13 && col < 7);   // Bottom-left finder
            }
        }
    }
}