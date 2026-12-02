import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMainSmoke() {
        // Run main to ensure it does not throw any exceptions and returns normally
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main method threw an exception unexpectedly: " + e.getMessage());
        }
    }

    @Test
    void testEncodeToMatrixAndRenderAsciiStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRepresentation = Main.renderAscii(matrix);
        
        // Check dimensions
        assertEquals(21, matrix.length);
        assertTrue(Arrays.stream(matrix).allMatch(row -> row.length == 21));

        // Check ASCII rendering size and content
        String expectedAscii = 
            ".#####...###.....#####............\n" +
            ".#....#..#.#.....#....#...........\n" +
            ".#....#..##......#....#...........\n" +
            ".#####...#.......#####............\n" +
            ".#.........#.......#..............\n" +
            ".#.........#.......#..............\n" +
            ".#####.....#####.....#####........\n" +
            ".................................\n" +
            ".................................\n" +
            "...#.#..........................\n" +
            "...##.........................\n" +
            "...#.#..........................\n" +
            ".................................\n" +
            "........#####........#####......\n" +
            "........#....#.......#....#.....\n" +
            "........#####........#####......\n" +
            "........#............#..........\n" +
            "........#####........#####......\n" +
            ".................................\n" +
            ".................................\n" +
            "...#.#..........................\n" +
            "...##.........................\n" +
            "...#.#..........................\n";

        assertEquals(expectedAscii, asciiRepresentation);
    }

    @Test
    void testValidateAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    void testValidateFailsForDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (ensure it's not in a reserved area)
        flipDataCell(matrix);
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }

    @Test
    void testValidateFailsForFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one bit in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }

    private void flipDataCell(boolean[][] matrix) {
        List<int[]> coordinates = new Main.ModuleMatrix().dataCellsOrder(Main.MATRIX_SIZE);
        
        // Ensure we get a valid data bit coordinate
        if (!coordinates.isEmpty()) {
            int[] coord = coordinates.get(coordinates.size() - 1); // Flip last data bit
            matrix[coord[0]][coord[1]] = !matrix[coord[0]][coord[1]];
        }
    }
}