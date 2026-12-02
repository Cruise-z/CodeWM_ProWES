
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    @Test
    public void testMainSmokeRun() {
        // This test ensures Main.main runs without exceptions or side effects
        Main.main(new String[]{}); // Call the main method without any arguments
        // No assertions needed as the method should simply execute without errors
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload does not match the original");
    }

    @Test
    public void testASCIIRenderStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);

        // Check dimensions
        String[] lines = renderedMatrix.split("\n");
        assertEquals(ModuleMatrix.MATRIX_SIZE, lines.length, "Rendered matrix has incorrect number of lines");
        for (String line : lines) {
            assertEquals(ModuleMatrix.MATRIX_SIZE, line.length(), "Rendered matrix has incorrect line width");
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Rendered character must be '#' or '.'");
            }
        }
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "PAYLOAD";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip a random data bit
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        if (!dataCells.isEmpty()) {
            int[] cell = dataCells.get(0);
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Flip the bit
        } else {
            fail("Failed to find any data cells to corrupt in the matrix");
        }

        assertFalse(Main.validate(matrix));

        // Ensure detection throws an exception on corruption
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception.getMessage(), "Expected exception message on detection of corrupted matrix");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Alter a cell in a finder pattern
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        for (int[] cell : dataCells) {
            if (cell[0] < FinderPattern.TEMPLATE_SIZE && cell[1] < FinderPattern.TEMPLATE_SIZE) {
                // This cell is part of the finder pattern in the top-left corner
                matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Flip the bit
                break;
            }
        }

        assertFalse(Main.validate(matrix));

        // Ensure detection throws an exception on corruption
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception.getMessage(), "Expected exception message on detection of corrupted matrix");
    }
}