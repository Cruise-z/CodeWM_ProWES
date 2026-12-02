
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
        String renderedMatrix = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload, "Detected payload does not match the original payload");
        assertEquals(21, renderedMatrix.split("\n").length, "Rendered matrix does not have 21 lines");
        assertEquals(21, renderedMatrix.split("\n")[0].length(), "Each line of the rendered matrix does not have 21 characters");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random data bit (excluding reserved cells)
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        int dataCellIndex = dataCells.size() / 2; // Middle data cell
        int[] pos = dataCells.get(dataCellIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];

        assertFalse(Main.validate(matrix), "Matrix validation should fail after data cell corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect payload should throw exception after data cell corruption");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the top-left finder pattern
        FinderPattern fp = new FinderPattern();
        List<int[]> quietZone = fp.quietZoneCells(0, 0);
        for (int[] pos : quietZone) {
            matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]]; // Flip quiet zone cell
        }
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                matrix[y][x] = !matrix[y][x]; // Flip finder pattern cell
            }
        }

        assertFalse(Main.validate(matrix), "Matrix validation should fail after finder pattern corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect payload should throw exception after finder pattern corruption");
    }
}