import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMain() {
        // Run main to ensure it executes without errors
        Main.main(new String[]{});
    }

    @Test
    void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        
        // Check dimensions
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        
        // Check ASCII rendering size and basic structure
        String[] lines = asciiRender.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
        }
        
        // Check that the ASCII rendering contains the finder patterns
        assertTrue(lines[0].startsWith("#####....#####"), "Top-left finder pattern mismatch");
        assertTrue(lines[6].startsWith("#####....#####"), "Top-left finder pattern mismatch");
        assertTrue(lines[14].startsWith("#####........"), "Bottom-left finder pattern mismatch");
        assertTrue(lines[14].substring(14).startsWith("#####"), "Bottom-left finder pattern mismatch");
        assertTrue(lines[0].substring(14).startsWith("#####"), "Top-right finder pattern mismatch");
        assertTrue(lines[6].substring(14).startsWith("#####"), "Top-right finder pattern mismatch");
        
        // Validate the matrix
        assertTrue(Main.validate(matrix));
    }

    @Test
    void testDetectPayload() {
        String payload = "WORLD";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Detect payload and compare with the original
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testDataCellCorruption() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        List<int[]> dataCells = ModuleMatrix.dataCellsOrder(21);
        
        int[] firstDataCell = dataCells.get(0);
        int row = firstDataCell[0];
        int col = firstDataCell[1];
        
        matrix[row][col] = !matrix[row][col];
        
        // Validate the corrupted matrix
        assertFalse(Main.validate(matrix));
        
        // Try to detect payload from corrupted matrix
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one cell of the top-left finder pattern
        matrix[1][1] = !matrix[1][1];
        
        // Validate the corrupted matrix
        assertFalse(Main.validate(matrix));
        
        // Try to detect payload from corrupted matrix
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}