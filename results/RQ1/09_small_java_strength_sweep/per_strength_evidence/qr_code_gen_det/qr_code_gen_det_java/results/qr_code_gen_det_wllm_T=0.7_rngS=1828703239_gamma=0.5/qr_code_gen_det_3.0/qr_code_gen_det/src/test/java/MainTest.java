
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures Main.main runs without exceptions or side effects
        Main.main(new String[0]);
        // No assertion needed as long as no exception is thrown
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));

        String renderedMatrix = Main.renderAscii(matrix);
        assertNotNull(renderedMatrix);
        assertEquals(21, renderedMatrix.split("\n").length); // 21 lines for 21x21 matrix
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a single data bit
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        assertFalse(dataCells.isEmpty());
        int[] cellToFlip = dataCells.get(0);
        matrix[cellToFlip[0]][cellToFlip[1]] = !matrix[cellToFlip[0]][cellToFlip[1]];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern
        FinderPattern fp = new FinderPattern();
        for (int[] corner : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            List<int[]> cells = fp.quietZoneCells(corner[0], corner[1]);
            if (!cells.isEmpty()) {
                int[] cellToAlter = cells.get(0);
                matrix[cellToAlter[0]][cellToAlter[1]] = !matrix[cellToAlter[0]][cellToAlter[1]];
                assertFalse(fp.validate(matrix, corner[0], corner[1]));
                assertFalse(Main.validate(matrix));
                Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                assertNotNull(exception.getMessage());
                return;
            }
        }
        // If we reach here, it means no quiet zones were found, which is unlikely and indicates a flaw in test setup
        fail("Test setup failed: No finder pattern cells were found to alter.");
    }
}