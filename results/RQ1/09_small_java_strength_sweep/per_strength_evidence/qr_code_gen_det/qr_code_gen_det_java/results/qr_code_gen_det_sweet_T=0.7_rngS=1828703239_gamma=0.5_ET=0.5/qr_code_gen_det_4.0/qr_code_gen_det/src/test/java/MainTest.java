
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects.
        Main.main(new String[]{}); // No assertion needed as long as no exception is thrown
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix), "Matrix validation failed");
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Decoded payload does not match the original");
        assertEquals(21, renderedMatrix.split("\n").length, "Rendered ASCII does not have 21 lines");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a random valid data bit (excluding reserved cells)
        List<int[]> dataCells = new ModuleMatrix().dataCellsOrder(21);
        assertFalse(dataCells.isEmpty(), "No data cells found");
        int[] cellToFlip = dataCells.get(0);
        matrix[cellToFlip[1]][cellToFlip[0]] = !matrix[cellToFlip[1]][cellToFlip[0]];
        assertFalse(Main.validate(matrix), "Matrix validation did not fail after data bit corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix.", exception.getMessage(), "Incorrect exception message for data bit corruption");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a cell in the top-left finder pattern
        FinderPattern fp = new FinderPattern();
        List<int[]> quietZoneCells = fp.quietZoneCells(0, 0);
        assertFalse(quietZoneCells.isEmpty(), "No quiet zone cells found");
        int[] cellToAlter = quietZoneCells.get(0);
        matrix[cellToAlter[0]][cellToAlter[1]] = !matrix[cellToAlter[0]][cellToAlter[1]];
        assertFalse(Main.validate(matrix), "Matrix validation did not fail after finder pattern corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix.", exception.getMessage(), "Incorrect exception message for finder pattern corruption");
    }
}