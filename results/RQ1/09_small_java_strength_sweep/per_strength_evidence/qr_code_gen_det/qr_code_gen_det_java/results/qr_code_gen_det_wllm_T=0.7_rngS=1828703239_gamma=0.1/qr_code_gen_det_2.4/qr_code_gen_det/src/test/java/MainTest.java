
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with empty arguments
        Main.main(new String[]{});
        // This test ensures that Main.main runs without exceptions
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "ASCII rendering should not be null");
        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 lines for a 21x21 matrix");
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Encoded matrix should be valid");

        // Corrupt one data bit
        ModuleMatrix mm = new ModuleMatrix();
        List<int[]> dataCells = mm.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int[] firstDataCell = dataCells.get(0);
        matrix[firstDataCell[0]][firstDataCell[1]] = !matrix[firstDataCell[0]][firstDataCell[1]];

        assertFalse(Main.validate(matrix), "Matrix with corrupted data bit should be invalid");
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one data bit
        ModuleMatrix mm = new ModuleMatrix();
        List<int[]> dataCells = mm.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int[] firstDataCell = dataCells.get(0);
        matrix[firstDataCell[0]][firstDataCell[1]] = !matrix[firstDataCell[0]][firstDataCell[1]];

        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Corrupted matrix should throw IllegalArgumentException on detectPayload");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted finder pattern should throw IllegalArgumentException on detectPayload");
    }
}