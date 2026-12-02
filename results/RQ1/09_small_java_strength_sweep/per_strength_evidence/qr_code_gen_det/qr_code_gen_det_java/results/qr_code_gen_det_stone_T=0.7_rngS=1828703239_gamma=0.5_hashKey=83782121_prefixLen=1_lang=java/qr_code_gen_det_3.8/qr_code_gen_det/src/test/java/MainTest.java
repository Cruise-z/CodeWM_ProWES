import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod() {
        Main.main(new String[]{});
        // Since the main method does not cause any observable side effects, this test ensures it completes successfully.
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
    }

    @Test
    public void testValidateCorruptDataBit() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a single non-reserved data bit
        matrix[2][2] = !matrix[2][2];
        
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testValidateCorruptFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a single cell in the top-left finder pattern
        matrix[2][2] = !matrix[2][2];
        
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRendering() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiOutput = Main.renderAscii(matrix);
        
        String expectedOutput = 
            ".#####...###............." + "\n" +
            ".#...#.#.....#..........." + "\n" +
            ".#....######.........#####" + "\n" +
            ".#...#.#.....#..........." + "\n" +
            ".#####...###............." + "\n" +
            "#......#.##.............." + "\n" +
            "#.....#.#.#.#............" + "\n" +
            "#.....#.#.#.#............" + "\n" +
            "#......#.##.............." + "\n" +
            "..###......###..........." + "\n" +
            "..#.#.........#.........." + "\n" +
            "..###......###..........." + "\n" +
            ".............##..........#" + "\n" +
            ".............#.#.........#" + "\n" +
            ".............##..........#" + "\n" +
            "#......#.##..............#" + "\n" +
            "#.....#.#.#.#.........####" + "\n" +
            "#.....#.#.#.#.........#..." + "\n" +
            "#......#.##.............#." + "\n" +
            "..###......###........#..." + "\n" +
            "..#.#.........#.......#..." + "\n" +
            "..###......###........####" + "\n";
        
        assertEquals(expectedOutput, asciiOutput);
    }
}