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
        assertNotNull(matrix);
        assertTrue(Validator.isValid(matrix));

        String asciiRender = Main.renderAscii(matrix);
        String expectedAsciiRender = 
            "#######.#............\n" +
            "#.....#.#############\n" +
            "#.....#.#############\n" +
            "#.....#.#############\n" +
            "#.....#.#############\n" +
            "#.....#.#############\n" +
            "#######.#............\n" +
            "............#.......#\n" +
            "............#.......#\n" +
            "............#.......#\n" +
            "...###.........###...\n" +
            "...#.#.........#.#...\n" +
            "...###.........###...\n" +
            ".#.#.#.#.#.#.#.#.#.#.\n" +
            ".#.#.#.#.#.#.#.#.#.#.\n" +
            ".#.#.#.#.#.#.#.#.#.#.\n" +
            ".#.#.#.#.#.#.#.#.#.#.\n" +
            ".#.#.#.#.#.#.#.#.#.#.\n" +
            ".#.#.#.#.#.#.#.#.#.#.\n" +
            ".#.#.#.#.#.#.#.#.#.#.\n" +
            ".#.#.#.#.#.#.#.#.#.#.";
        assertEquals(expectedAsciiRender, asciiRender);
    }

    @Test
    void testValidateAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip one data bit (ensure not reserved)
        int flippedRow = 8;
        int flippedCol = 8;
        if (ModuleMatrix.isReserved(flippedRow, flippedCol)) {
            flippedRow = 8;
            flippedCol = 9;
        }
        matrix[flippedRow][flippedCol] = !matrix[flippedRow][flippedCol];

        assertFalse(Main.validate(matrix));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().equals("Invalid matrix"));
    }

    @Test
    void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip one finder pattern bit (ensure not reserved)
        int flippedRow = 0;
        int flippedCol = 0;
        matrix[flippedRow][flippedCol] = !matrix[flippedRow][flippedCol];

        assertFalse(Main.validate(matrix));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().equals("Invalid matrix"));
    }
}