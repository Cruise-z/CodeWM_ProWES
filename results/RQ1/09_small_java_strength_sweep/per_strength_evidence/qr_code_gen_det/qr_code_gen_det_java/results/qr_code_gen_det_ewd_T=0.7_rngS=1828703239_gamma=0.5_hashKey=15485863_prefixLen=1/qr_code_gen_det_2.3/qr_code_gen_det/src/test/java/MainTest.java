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
        int dataIndex = dataOrder.size() / 2; // Select a middle data cell to corrupt
        int row = dataOrder.get(dataIndex)[0];
        int col = dataOrder.get(dataIndex)[1];
        matrix[row][col] = !matrix[row][col];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));

        // Alter a cell in the top-left finder pattern to introduce corruption
        int row = 3; // Middle row of the top-left finder pattern
        int col = 3; // Middle column of the top-left finder pattern
        matrix[row][col] = !matrix[row][col];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    // Nested class to access package-private methods from Main
    static class ModuleMatrix {
        static List<int[]> dataCellsOrder(int size) {
            return Main.ModuleMatrix.dataCellsOrder(size);
        }
    }
}