
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Ensure the main method runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload does not match the original payload.");
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        assertNotNull(asciiRendering, "ASCII rendering should not be null.");
        assertEquals(21, asciiRendering.split("\n").length, "ASCII rendering should have 21 lines.");
    }

    @Test
    public void testValidateCorruptedMatrix() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the matrix by flipping a single data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        int dataCellIndex = dataCells.size() / 2; // Choose a middle data cell
        int[] cell = dataCells.get(dataCellIndex);
        matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];

        assertFalse(Main.validate(matrix), "Corrupted matrix should not validate.");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Corrupted matrix should throw IllegalArgumentException on detection.");
    }

    @Test
    public void testValidateCorruptedFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the finder pattern by changing a single cell
        FinderPattern fp = new FinderPattern();
        int row = 0;
        int col = 0;
        List<int[]> finderCells = new ArrayList<>();
        for (int r = row; r < row + fp.FINDER_SIZE; r++) {
            for (int c = col; c < col + fp.FINDER_SIZE; c++) {
                finderCells.add(new int[]{r, c});
            }
        }
        int corruptedCellIndex = finderCells.size() / 2; // Choose a middle cell in the finder pattern
        int[] cell = finderCells.get(corruptedCellIndex);
        matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should not validate.");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Matrix with corrupted finder pattern should throw IllegalArgumentException on detection.");
    }
}