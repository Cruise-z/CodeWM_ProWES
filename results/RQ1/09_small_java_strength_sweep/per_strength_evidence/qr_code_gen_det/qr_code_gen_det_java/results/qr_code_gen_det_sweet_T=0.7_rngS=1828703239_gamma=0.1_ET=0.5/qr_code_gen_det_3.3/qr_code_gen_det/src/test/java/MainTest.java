
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Verify that Main.main() runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayloadRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload must match the original payload");
    }

    @Test
    public void testRenderAsciiStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII must not be null");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII must have 21 lines");
        assertEquals(21 * 22, ascii.length(), "Rendered ASCII must have 21*22 characters including newlines");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        int[] cellToFlip = dataCells.get(0); // First data cell
        matrix[cellToFlip[0]][cellToFlip[1]] = !matrix[cellToFlip[0]][cellToFlip[1]];

        assertFalse(Main.validate(matrix), "Matrix with flipped data bit must be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Attempt to detect payload in a corrupted matrix must throw an exception");

        assertNotNull(exception.getMessage(), "Exception message must not be null");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0]; // Top-left corner of top-left finder pattern

        assertFalse(Main.validate(matrix), "Matrix with altered finder pattern must be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Attempt to detect payload in a corrupted matrix must throw an exception");

        assertNotNull(exception.getMessage(), "Exception message must not be null");
    }
}