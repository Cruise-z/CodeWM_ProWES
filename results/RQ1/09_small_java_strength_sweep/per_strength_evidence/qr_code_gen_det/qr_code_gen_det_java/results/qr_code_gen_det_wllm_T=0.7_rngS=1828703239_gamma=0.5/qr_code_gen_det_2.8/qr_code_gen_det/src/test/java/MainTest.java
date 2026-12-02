
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures Main.main runs without exceptions or side effects
        Main.main(new String[0]);
        // No assertion needed as the method should return without errors
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));

        String asciiRendering = Main.renderAscii(matrix);
        assertNotNull(asciiRendering);
        assertEquals(21, asciiRendering.split("\n").length); // 21 lines for 21x21 matrix
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a single data bit
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        assertFalse(dataCells.isEmpty());
        int[] cellToFlip = dataCells.get(0);
        matrix[cellToFlip[1]][cellToFlip[0]] = !matrix[cellToFlip[1]][cellToFlip[0]];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern
        FinderPattern pattern = new FinderPattern();
        for (int y = 0; y < FinderPattern.PATTERN_SIZE; y++) {
            for (int x = 0; x < FinderPattern.PATTERN_SIZE; x++) {
                if (pattern.getTemplateValue(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception.getMessage());
    }
}