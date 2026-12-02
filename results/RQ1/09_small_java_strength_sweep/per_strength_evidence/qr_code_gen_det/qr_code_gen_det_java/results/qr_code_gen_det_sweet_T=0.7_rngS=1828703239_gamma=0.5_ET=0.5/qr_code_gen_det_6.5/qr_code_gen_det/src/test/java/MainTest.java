
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Ensure the main method runs without exceptions or side effects
        Main.main(new String[]{}); // No arguments expected for deterministic flow
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertNotNull(matrix);
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length); // 21 lines for 21x21 matrix
    }

    @Test
    public void testValidateRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip a single data bit to simulate corruption
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        assertFalse(dataCells.isEmpty());
        int[] cellToAlter = dataCells.get(0);
        matrix[cellToAlter[0]][cellToAlter[1]] = !matrix[cellToAlter[0]][cellToAlter[1]];

        assertFalse(Main.validate(matrix));

        // Detection should throw an exception on corruption
        RuntimeException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.detectPayload(matrix)
        );
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Alter a cell in a finder pattern to simulate corruption
        // Top-left finder pattern at (0,0) should be safe to alter
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));

        // Detection should throw an exception on corruption
        RuntimeException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.detectPayload(matrix)
        );
        assertNotNull(exception.getMessage());
    }
}