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
            "#.....#.#............\n" +
            "#.....#.#############\n" +
            "#######.#............\n" +
            "#.....#.#............\n" +
            "#.....#.#............\n" +
            "...#...#.#............\n" +
            "...###...#.#####.....\n" +
            "...#...#.#####.....\n" +
            "...#...#.#####.....\n" +
            "............#.......#\n" +
            "............#.......#\n" +
            "............#.......#\n" +
            "#############.......#\n" +
            ".#....#.#............\n" +
            ".#....#.#............\n" +
            ".######.#............\n" +
            ".#....#.#............\n" +
            ".#....#.#............\n" +
            ".######.#............\n";

        String asciiRendering = Main.renderAscii(Main.encodeToMatrix("HELLO"));
        assertEquals(expectedAscii, asciiRendering);
    }

    @Test
    public void testDataCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        // Flip one data bit (avoid flipping reserved cells)
        flipDataCell(matrix, 8, 8);

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }

    @Test
    public void testFinderCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        // Flip one cell in a finder pattern
        flipDataCell(matrix, 0, 0);

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("finder"));
    }

    private void flipDataCell(boolean[][] matrix, int row, int col) {
        if (!ModuleMatrix.isReserved(row, col)) {
            matrix[row][col] = !matrix[row][col];
        } else {
            throw new IllegalArgumentException("Attempted to flip a reserved finder cell");
        }
    }

    private static class ModuleMatrix extends Main.ModuleMatrix {}
}