
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Ensure the main method runs without exceptions or side effects
        Main.main(new String[]{}); // No arguments expected for deterministic flow
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        String asciiRendering = Main.renderAscii(matrix);
        assertNotNull(asciiRendering);
        assertEquals(21, asciiRendering.split("\n").length); // 21 lines for 21x21 matrix
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random valid data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        assertFalse(dataCells.isEmpty());

        int[] randomDataCell = dataCells.get(0);
        matrix[randomDataCell[0]][randomDataCell[1]] = !matrix[randomDataCell[0]][randomDataCell[1]];

        assertFalse(Main.validate(matrix));

        // Ensure detection fails due to corruption
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in a finder pattern
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        assertFalse(dataCells.isEmpty());

        // Choose a cell known to be part of a finder pattern, e.g., center of top-left
        matrix[3][3] = !matrix[3][3]; // Top-left corner of top-left finder pattern

        assertFalse(Main.validate(matrix));

        // Ensure detection fails due to corruption
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}