
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and ensure it completes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Encoded and detected payload should match");
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "ASCII representation should not be null");
        assertFalse(ascii.isEmpty(), "ASCII representation should not be empty");
        assertEquals(21, ascii.split("\n").length, "ASCII representation should have 21 lines");
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Valid matrix should pass validation");
    }

    @Test
    public void testCorruptionRejectionDataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random non-reserved data bit
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int randomIndex = (int) (Math.random() * dataCells.size());
        int[] pos = dataCells.get(randomIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];

        assertFalse(Main.validate(matrix), "Matrix with flipped data bit should fail validation");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with flipped data bit should throw on detect");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in a finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with altered finder pattern should fail validation");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with altered finder pattern should throw on detect");
    }
}