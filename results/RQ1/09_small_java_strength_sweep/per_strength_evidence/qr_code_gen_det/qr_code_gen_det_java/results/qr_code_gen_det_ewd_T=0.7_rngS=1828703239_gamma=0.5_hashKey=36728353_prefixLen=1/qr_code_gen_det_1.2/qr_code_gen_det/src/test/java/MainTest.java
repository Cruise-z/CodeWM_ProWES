import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Smoke test to ensure main does not throw any exceptions
        Main.main(new String[]{});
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
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String expectedAscii = 
            "#######..............######....\n" +
            "#.....#..............#.....#...\n" +
            "#.....#..............#.....#...\n" +
            "#.....#..............#.....#...\n" +
            "#######..............######....\n" +
            "...............................#\n" +
            "...............................#\n" +
            "...............................#\n" +
            "...............................#\n" +
            "...............................#\n" +
            "...............................#\n" +
            "...............................#\n" +
            "...............................#\n" +
            "#####..............#####.......\n" +
            "#.....#..............#.....#...\n" +
            "#.....#..............#.....#...\n" +
            "#.....#..............#.....#...\n" +
            "#####..............#####.......\n" +
            "...............................#\n" +
            "...............................#\n" +
            "...............................#\n" +
            "...............................#\n" +
            "...............................#\n" +
            "...............................#\n" +
            "...............................#\n";
        assertEquals(expectedAscii, ascii);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a data bit (avoiding reserved cells)
        matrix[5][5] = !matrix[5][5];
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell
        matrix[1][1] = !matrix[1][1];
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}