import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain_smokeRun() {
        // This test ensures that Main.main() can run without throwing any exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip_encodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        // Verify ASCII rendering dimensions
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
        }

        // Verify roundtrip correctness
        assertTrue(valid);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testCorruption_dataCellRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        int[] cell = findFirstNonReservedCell(matrix);
        matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];

        // Verify matrix is invalid and decode throws exception
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testCorruption_finderPatternRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in a finder pattern
        matrix[1][1] = !matrix[1][1];

        // Verify matrix is invalid and decode throws exception
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    private int[] findFirstNonReservedCell(boolean[][] matrix) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(Main.MATRIX_SIZE);
        return dataCells.get(0);
    }
}