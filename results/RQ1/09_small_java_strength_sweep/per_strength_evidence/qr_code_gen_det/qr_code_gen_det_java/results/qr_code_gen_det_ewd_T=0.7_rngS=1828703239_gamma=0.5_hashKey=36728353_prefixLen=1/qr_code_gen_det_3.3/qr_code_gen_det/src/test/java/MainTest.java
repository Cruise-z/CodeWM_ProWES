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
            "...###.....#####.....#####.....\n" +
            "...###.....#####.....#####.....\n" +
            "...###.....#####.....#####.....\n" +
            "...###..........................\n" +
            "...###..........................\n" +
            "...###..........................\n" +
            "............###.................\n" +
            "............###.................\n" +
            "............###.................\n" +
            "............###..........................\n" +
            "............###..........................\n" +
            "............###..........................\n" +
            "#####.....#####.....#####.................\n" +
            "#####.....#####.....#####.................\n" +
            "#####.....#####.....#####.................\n" +
            "#####..................................\n" +
            "#####..................................\n" +
            "#####..................................\n" +
            ".........................................\n" +
            ".........................................\n" +
            ".........................................";

        boolean[][] matrix = Main.newMatrix(21); // Assuming a static method for creating a matrix in Main or helper
        String asciiRender = Main.renderAscii(matrix);
        assertEquals(expectedAscii, asciiRender);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (ensure not flipping a reserved bit)
        boolean[][] flippedMatrix = flipRandomDataCell(matrix);
        
        assertFalse(Main.validate(flippedMatrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(flippedMatrix);
        });
        assertTrue(exception.getMessage().contains("Matrix is invalid"));
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Modify a finder pattern cell
        boolean[][] corruptedMatrix = corruptRandomFinderCell(matrix);
        
        assertFalse(Main.validate(corruptedMatrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        });
        assertTrue(exception.getMessage().contains("Matrix is invalid"));
    }

    private boolean[][] flipRandomDataCell(boolean[][] matrix) {
        ModuleMatrix moduleMatrix = new Main.ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(matrix.length);
        
        if (!dataCells.isEmpty()) {
            int index = dataCells.size() - 1; // Flip last data cell
            int[] coord = dataCells.get(index);
            matrix[coord[0]][coord[1]] = !matrix[coord[0]][coord[1]];
        }
        
        return matrix;
    }

    private boolean[][] corruptRandomFinderCell(boolean[][] matrix) {
        int finderX = 0; // Top-left finder
        int finderY = 0; // Top-left finder
        
        int offset = 3; // Modify a corner of the finder
        int x = finderX + offset;
        int y = finderY + offset;
        
        if (x < matrix.length && y < matrix[0].length) {
            matrix[x][y] = !matrix[x][y];
        }
        
        return matrix;
    }
}