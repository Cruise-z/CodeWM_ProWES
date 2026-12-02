
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Verify that Main.main() runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        // Encode a sample payload and then decode it to verify roundtrip correctness
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testRenderAsciiStability() {
        // Encode a sample payload and verify the ASCII rendering
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length); // 21 lines for 21x21 matrix
    }

    @Test
    public void testValidateMatrixWithCorruptedDataBit() {
        // Encode a sample payload, corrupt a data bit, and verify validation failure
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> order = matrixHelper.dataCellsOrder(matrix.length);
        int dataCellIndex = order.size() / 2; // Pick a middle data cell
        int[] cell = order.get(dataCellIndex);
        matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Flip the bit

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testValidateMatrixWithCorruptedFinderPattern() {
        // Encode a sample payload, corrupt a finder pattern, and verify validation failure
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        matrix[0][0] = !matrix[0][0]; // Corrupt one cell of the top-left finder pattern

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}