import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main() runs without throwing any exceptions.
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
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));

        // Flip a data bit to introduce corruption
        List<int[]> dataCells = ModuleMatrix.dataCellsOrder(matrix.length);
        int[] cellToFlip = dataCells.get(1); // Choose an arbitrary data cell to corrupt
        matrix[cellToFlip[0]][cellToFlip[1]] = !matrix[cellToFlip[0]][cellToFlip[1]];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));

        // Alter a cell in the top-left finder pattern to introduce corruption
        int row = 0;
        int col = 0;
        matrix[row][col] = !matrix[row][col];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}