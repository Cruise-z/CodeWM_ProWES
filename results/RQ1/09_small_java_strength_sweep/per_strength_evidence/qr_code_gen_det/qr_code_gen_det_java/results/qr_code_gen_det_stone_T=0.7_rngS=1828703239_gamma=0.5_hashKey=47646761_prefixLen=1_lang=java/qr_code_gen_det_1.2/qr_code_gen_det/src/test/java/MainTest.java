import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(421, ascii.length()); // 21 lines * (21 characters + newline)
        assertTrue(ascii.contains("#")); // Ensure at least one black cell
        assertTrue(ascii.contains(".")); // Ensure at least one white cell
    }

    @Test
    public void testValidateWithCorruptedDataBit() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip one non-reserved bit
        flipNonReservedBit(matrix);
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testValidateWithCorruptedFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Corrupt one cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    private void flipNonReservedBit(boolean[][] matrix) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        int[] pos = dataCells.get(0); // Get the first data cell position
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]]; // Flip the bit
    }
}