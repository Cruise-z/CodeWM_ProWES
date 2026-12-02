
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
        assertEquals(payload, detectedPayload, "Original payload must match detected payload after encode and decode");
    }

    @Test
    public void testAsciiRenderingStability() {
        boolean[][] matrix = Main.encodeToMatrix("WORLD");
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII must not be null");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII must have 21 lines for a 21x21 matrix");
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length(), "Each line in ASCII rendering must have 21 characters");
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("TEST");
        // Flip a random non-reserved data bit
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(21);
        int dataIndex = 10; // Example index, safe to assume it's non-reserved
        int[] cell = dataCells.get(dataIndex);
        matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];

        assertFalse(Main.validate(matrix), "Matrix with flipped data bit must be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception.getMessage(), "Exception message must not be null for invalid matrix");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("QR");
        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with altered finder pattern must be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception.getMessage(), "Exception message must not be null for invalid matrix");
    }
}