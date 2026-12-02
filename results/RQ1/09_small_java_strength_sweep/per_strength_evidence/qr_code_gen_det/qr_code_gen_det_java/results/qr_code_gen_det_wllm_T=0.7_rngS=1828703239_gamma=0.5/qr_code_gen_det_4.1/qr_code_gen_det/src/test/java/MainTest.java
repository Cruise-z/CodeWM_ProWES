
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    @Test
    public void testMain() {
        // Call the main method and verify it completes successfully without exceptions
        Main.main(new String[]{});  // No arguments expected in this case
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertNotNull(matrix, "Matrix should not be null");

        String renderedMatrix = Main.renderAscii(matrix);
        assertNotNull(renderedMatrix, "Rendered matrix should not be null or empty");
        assertEquals(21, renderedMatrix.split("\n").length, "Rendered matrix should have exactly 21 lines");
    }

    @Test
    public void testValidateMatrix() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Generated matrix should be valid");

        // Flip a finder pattern to invalidate matrix
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Matrix with altered finder pattern should be invalid");
    }

    @Test
    public void testDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload, "Detected payload should match the input payload");

        // Flip a data bit to invalidate matrix
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        matrix[dataCells.get(0)[1]][dataCells.get(0)[0]] = !matrix[dataCells.get(0)[1]][dataCells.get(0)[0]];
        
        // Validate and detection should now fail
        assertFalse(Main.validate(matrix), "Altered matrix should be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception.getMessage(), "Exception message should be present");
    }
}