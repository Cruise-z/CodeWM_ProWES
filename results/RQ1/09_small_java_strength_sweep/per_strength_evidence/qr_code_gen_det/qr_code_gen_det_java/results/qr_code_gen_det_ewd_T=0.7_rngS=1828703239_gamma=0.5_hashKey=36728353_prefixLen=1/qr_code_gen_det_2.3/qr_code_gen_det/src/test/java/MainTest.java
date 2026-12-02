import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMainSmoke() {
        // Smoke test to ensure main does not throw any exceptions
        Main.main(new String[0]);
    }

    @Test
    void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        String expectedRendering =
            "###########............\n" +
            "#............#.......#\n" +
            "#............#.......#\n" +
            "#............#.......#\n" +
            "#............#.......#\n" +
            "#............#.......#\n" +
            "###########............\n" +
            ".....................#\n" +
            ".....................#\n" +
            ".#####.................#\n" +
            ".#..#..................\n" +
            ".#..#..................\n" +
            ".#####.................#\n" +
            ".................#####.\n" +
            ".................#..#.\n" +
            ".................#..#.\n" +
            ".................#####.\n" +
            ".................#.....\n" +
            ".................#.....\n" +
            ".................#.....\n" +
            ".................#.....\n" +
            ".................#.....";
        assertEquals(expectedRendering, asciiRendering);
    }

    @Test
    void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (avoid reserved cells)
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one cell in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}