import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main completes without throwing exceptions
        Main.main(new String[0]);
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
        String asciiRender = Main.renderAscii(matrix);
        assertNotNull(asciiRender, "ASCII rendering should not be null");
        assertEquals(21, asciiRender.split("\n").length, "ASCII rendering should have 21 lines");
        assertTrue(asciiRender.contains("#"), "ASCII rendering should contain '#' characters");
        assertTrue(asciiRender.contains("."), "ASCII rendering should contain '.' characters");
    }

    @Test
    public void testValidateWithCorruptedDataBit() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a non-reserved data bit
        List<int[]> dataCells = ModuleMatrix.dataCellsOrder(matrix.length);
        if (!dataCells.isEmpty()) {
            int[] firstDataCell = dataCells.get(0);
            matrix[firstDataCell[0]][firstDataCell[1]] = !matrix[firstDataCell[0]][firstDataCell[1]];
        }

        assertFalse(Main.validate(matrix), "Matrix with corrupted data bit should not validate");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detecting payload from corrupted matrix should throw IllegalArgumentException");
    }

    @Test
    public void testValidateWithCorruptedFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0]; // Alter the top-left finder pattern

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should not validate");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detecting payload from corrupted matrix should throw IllegalArgumentException");
    }
}