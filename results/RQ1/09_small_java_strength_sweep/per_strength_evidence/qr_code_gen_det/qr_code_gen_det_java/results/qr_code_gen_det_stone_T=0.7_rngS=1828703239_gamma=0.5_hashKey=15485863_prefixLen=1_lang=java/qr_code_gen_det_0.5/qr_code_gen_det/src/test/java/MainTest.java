import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Run the main method to ensure it executes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);

        assertNotNull(matrix);
        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertNotNull(asciiRendering);
        assertEquals(21, asciiRendering.split("\n").length);
    }

    @Test
    public void testValidateAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testCorruptionRejection_DataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        List<int[]> order = matrixGenerator.dataCellsOrder(matrix.length);
        if (!order.isEmpty()) {
            int[] coord = order.get(0);
            matrix[coord[0]][coord[1]] = !matrix[coord[0]][coord[1]];

            assertFalse(Main.validate(matrix));
            assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        }
    }

    @Test
    public void testCorruptionRejection_FinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        FinderPattern finder = new FinderPattern();
        int row = 0;
        int col = 0;
        for (int r = 0; r < FinderPattern.FINDER_PATTERN_TEMPLATE.length; r++) {
            for (int c = 0; c < FinderPattern.FINDER_PATTERN_TEMPLATE[r].length; c++) {
                matrix[row + r][col + c] = !matrix[row + r][col + c];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

                // Restore the cell
                matrix[row + r][col + c] = FinderPattern.FINDER_PATTERN_TEMPLATE[r][c];
            }
        }
    }
}