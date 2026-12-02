
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects.
        Main.main(new String[]{}); // Call the main method without arguments
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        // Encode a payload and check the matrix dimensions and ASCII rendering
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length); // Check that there are 21 lines
    }

    @Test
    public void testFullCycleEncodeValidateDetect() {
        // Encode payload, validate the matrix, and check detection
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        // Encode payload, corrupt a data bit, check invalidation and detection exception
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Perturb a single data cell
        for (int[] cell : new ModuleMatrix().dataCellsOrder(21)) {
            if (!matrix[cell[0]][cell[1]]) { // Only change white cells to black
                matrix[cell[0]][cell[1]] = true;
                break;
            }
        }

        assertFalse(Main.validate(matrix));

        // Detection should now fail because the matrix is corrupted
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        // Encode payload, corrupt a finder pattern, check invalidation and detection exception
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Perturb a single cell in a finder pattern
        for (int[] cell : new FinderPattern().quietZoneCells(0, 0)) {
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Flip the bit
            break;
        }

        assertFalse(Main.validate(matrix));

        // Detection should now fail because the matrix is corrupted
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}