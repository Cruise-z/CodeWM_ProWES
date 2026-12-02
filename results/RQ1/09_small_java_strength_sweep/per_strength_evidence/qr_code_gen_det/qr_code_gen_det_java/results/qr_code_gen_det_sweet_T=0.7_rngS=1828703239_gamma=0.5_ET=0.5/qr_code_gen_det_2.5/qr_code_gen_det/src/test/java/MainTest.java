
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload, "Detected payload does not match the original payload");
        assertEquals(21, matrix.length, "Matrix height is not 21");
        assertEquals(21, matrix[0].length, "Matrix width is not 21");
        assertEquals(441, renderedMatrix.chars().filter(ch -> ch == '\n').count(), "Rendered matrix does not have 21 lines");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        int[] cellToCorrupt = dataCells.get(0);
        matrix[cellToCorrupt[1]][cellToCorrupt[0]] = !matrix[cellToCorrupt[1]][cellToCorrupt[0]];

        assertFalse(Main.validate(matrix), "Matrix validation should fail after data cell corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage(), "Expected IllegalArgumentException with message 'Invalid matrix'");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix validation should fail after finder pattern corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage(), "Expected IllegalArgumentException with message 'Invalid matrix'");
    }
}