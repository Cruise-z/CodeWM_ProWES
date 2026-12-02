import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call main method and ensure it completes successfully without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match the original");

        // Validate the matrix
        assertTrue(Main.validate(matrix), "Matrix should be valid");
    }

    @Test
    public void testRenderAsciiStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String expectedAscii = 
            "#....###...####.#...##...###.#.....##..#####..#.#####..#.#####." +
            ".#...#.....#.....#....##...#.....#.#......#.##...#..#.....#." +
            "..###.....####..####.####.####..#.#......#.#####..#.#####..#" +
            "#....####.#.....#.....#.....#.#......#.##...#..#.....#..#.." +
            ".#...#.....#.....#.....#.....#.#......#.#####..#.#####..#.." +
            "..###.....####..####.####.####..#.#......#.##...#..........." +
            "#.............##..........#.....#.#......#.#####..........." +
            ".#.............##..........#.....#.#......#.##............." +
            "..###.............##..........####..#.#......#.#####........" +
            "#.............##..........#.....#.#......#.##............." +
            ".#.............##..........#.....#.#......#.#####..........." +
            "..###.....####..####.####.####..#.#......#.##............." +
            "#....####.#.....#.....#.....#.#......#.#####..........." +
            ".#...#.....#.....#.....#.....#.#......#.##............." +
            "..###.....####..####.####.####..#.#......#.#####..........." +
            "#.............##..........#.....#.#......#.##............." +
            ".#.............##..........#.....#.#......#.#####..........." +
            "..###.............##..........####..#.#......#.##............." +
            "#.............##..........#.....#.#......#.#####..........." +
            ".#.............##..........#.....#.#......#.##............." +
            "..###.............##..........####..#.#......#.#####........";
        assertEquals(expectedAscii, ascii.replaceAll("\n", ""), "ASCII rendering should match the expected output");
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a data bit
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should indicate invalid matrix");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a finder pattern cell
        matrix[3][3] = !matrix[3][3];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should indicate invalid matrix");
    }
}