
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
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(isValid, "Matrix should be valid after encoding");
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
        assertNotNull(ascii, "Rendered ASCII should not be null");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII should have 21 lines");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one non-reserved data bit
        ModuleMatrix mm = new ModuleMatrix();
        List<int[]> dataCells = mm.dataCellsOrder(21);
        int[] cellToFlip = dataCells.get(0); // Choose the first data cell
        matrix[cellToFlip[0]][cellToFlip[1]] = !matrix[cellToFlip[0]][cellToFlip[1]];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after data bit flip");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message should not be null");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter one cell in the top-left finder pattern
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder pattern alteration");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message should not be null");
    }
}