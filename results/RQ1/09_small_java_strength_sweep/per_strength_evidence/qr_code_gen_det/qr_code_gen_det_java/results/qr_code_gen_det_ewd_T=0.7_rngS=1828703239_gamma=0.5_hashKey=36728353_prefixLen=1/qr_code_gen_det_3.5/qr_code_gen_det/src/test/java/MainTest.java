import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Ensure that the main method runs without throwing any exceptions.
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should run without exceptions", e);
        }
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testRenderAsciiStability() {
        String expectedAscii = 
            "#######.#............\n" +
            "#.....#.#............\n" +
            "#.....#.#############\n" +
            "#.....#.#############\n" +
            "#.....#.#############\n" +
            "#######.#............\n" +
            "........#............\n" +
            "........#............\n" +
            "........#############\n" +
            "........#############\n" +
            "........#############\n" +
            "........#............\n" +
            "........#............\n" +
            "........#############\n" +
            "........#############\n" +
            "........#############\n" +
            "........#............\n" +
            "........#............\n" +
            ".#############.......#\n" +
            ".#############.......#\n" +
            ".#############.......#";
        
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(expectedAscii, asciiRendering);
    }

    @Test
    public void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (ensure not reserved)
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> cells = moduleMatrix.dataCellsOrder(Main.MATRIX_SIZE);
        int bitToFlip = 8; // Example bit position to flip, adjust if reserved
        int[] pos = cells.get(bitToFlip);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one cell of the top-left finder pattern
        int row = 3;
        int col = 3;
        matrix[row][col] = !matrix[row][col];
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}