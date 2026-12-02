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
        String asciiRendering = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        assertFalse(asciiRendering.isEmpty());
        assertTrue(isValid);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testCorruptionRejectionDataBit() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        int[] firstDataCell = dataCells.get(0);
        matrix[firstDataCell[0]][firstDataCell[1]] = !matrix[firstDataCell[0]][firstDataCell[1]];

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        assertFalse(isValid);
        assertEquals("Invalid matrix.", exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[3][3] = !matrix[3][3];

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        assertFalse(isValid);
        assertEquals("Invalid matrix.", exception.getMessage());
    }
}