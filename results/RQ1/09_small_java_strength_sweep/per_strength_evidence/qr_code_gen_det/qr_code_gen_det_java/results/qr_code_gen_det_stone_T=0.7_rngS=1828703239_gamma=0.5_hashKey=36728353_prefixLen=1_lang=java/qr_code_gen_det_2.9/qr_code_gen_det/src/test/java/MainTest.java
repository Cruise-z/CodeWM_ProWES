import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Smoke test to ensure Main.main runs without exceptions
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should run without throwing exceptions", e);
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
    public void testAsciiRendering() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        
        String expectedAscii = 
            ".#####...#####.......#####.....\n" +
            ".#....#..#....#.........#......\n" +
            ".#....#..#....#.........#......\n" +
            ".######..######.........#......\n" +
            ".#....#..#....#.........#......\n" +
            ".#....#..#....#.........#......\n" +
            ".#####...#####..........#......\n" +
            "............#..........................\n" +
            "............#..........................\n" +
            "............#..........................\n" +
            "............#..........................\n" +
            "............#..........................\n" +
            "............#..........................\n" +
            ".#####.................#####.......#####\n" +
            ".#....#.................#....#.....#....#\n" +
            ".#....#.................#....#.....#....#\n" +
            ".######.................#....#.....#####..\n" +
            ".#....#.................#....#.....#....#\n" +
            ".#....#.................#....#.....#....#\n" +
            ".#####.................#####.......#####..\n";

        assertEquals(expectedAscii, asciiRender);
    }

    @Test
    public void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one cell in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}