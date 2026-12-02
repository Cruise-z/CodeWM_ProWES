
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and verify it completes without exceptions or side effects
        Main.main(new String[0]);
        // Since Main.main does not produce output or side effects, we simply assert it runs without errors
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);

        // Verify the matrix dimensions are correct
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Verify the ASCII rendering is correct
        String expectedAscii = 
            "###########......" +
            "#.............." +
            "#.............." +
            "#.............." +
            "#######........" +
            "#.............." +
            "#.............." +
            "#.............." +
            "........#######" +
            "........#......" +
            "........#......" +
            "........#......" +
            ".......#######." +
            ".......#.......";
        String[] renderedLines = asciiRendering.split("\n");
        assertEquals(21, renderedLines.length);
        for (int i = 0; i < 21; i++) {
            assertEquals(21, renderedLines[i].length());
        }
        // Check that the rendering starts with the expected finder pattern
        assertEquals(expectedAscii.substring(0, 21), renderedLines[0]);
        assertEquals(expectedAscii.substring(21, 42), renderedLines[1]);
        assertEquals(expectedAscii.substring(42, 63), renderedLines[2]);
        assertEquals(expectedAscii.substring(63, 84), renderedLines[3]);
        assertEquals(expectedAscii.substring(84, 105), renderedLines[4]);
        assertEquals(expectedAscii.substring(105, 126), renderedLines[5]);
        assertEquals(expectedAscii.substring(126, 147), renderedLines[6]);
        assertEquals(expectedAscii.substring(147, 168), renderedLines[7]);
        assertEquals(expectedAscii.substring(168, 189), renderedLines[8]);
        assertEquals(expectedAscii.substring(189, 210), renderedLines[9]);
        assertEquals(expectedAscii.substring(210, 231), renderedLines[10]);
        assertEquals(expectedAscii.substring(231, 252), renderedLines[11]);
        assertEquals(expectedAscii.substring(252, 273), renderedLines[12]);
        assertEquals(expectedAscii.substring(273, 294), renderedLines[13]);
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip a data bit to corrupt the matrix
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> order = matrixHelper.dataCellsOrder(21);
        int dataBitIndex = 0; // Choose the first data bit
        int[] pos = order.get(dataBitIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];

        assertFalse(Main.validate(matrix));
    }

    @Test
    public void testDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload);

        // Flip a data bit to corrupt the matrix
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> order = matrixHelper.dataCellsOrder(21);
        int dataBitIndex = 0; // Choose the first data bit
        int[] pos = order.get(dataBitIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];

        // Ensure detection fails due to corruption
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));

        // Ensure detection fails due to corruption
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}