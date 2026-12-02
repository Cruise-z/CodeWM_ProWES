import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMainSmokeRun() {
        // Ensure that main does not throw any exceptions and returns without errors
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
            "............#.#...................\n" +
            "............###...................\n" +
            "............#.#...................\n" +
            ".................................\n" +
            ".#####..........................\n" +
            ".#....#..........................\n" +
            ".#....#..........................\n" +
            ".#####..........................\n" +
            ".#................................\n" +
            ".#................................\n" +
            ".#####..........................\n" +
            ".................................\n" +
            ".................................";
        
        assertEquals(expectedAscii, asciiRepresentation);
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
    void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (non-reserved)
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("Checksum mismatch"));
    }

    @Test
    void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one finder pattern cell
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("finder pattern"));
    }
}