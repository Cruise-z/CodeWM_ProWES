import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Smoke test to ensure Main.main runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        // Test encoding and decoding a short payload
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testAsciiRenderingStability() {
        // Test ASCII rendering produces expected output
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        // Expected output based on the deterministic encoding process
        String expectedAscii = 
            "###################......\n" +
            "#.....#.....#.....#....\n" +
            "#.....#.....#.....#....\n" +
            "#.....#.....#.....#....\n" +
            "###################....\n" +
            "........................#\n" +
            ".#.....................#\n" +
            ".#.....................#\n" +
            ".#.....................#\n" +
            ".#.....................#\n" +
            ".#.....................#\n" +
            ".#.....................#\n" +
            ".#.....................#\n" +
            ".#.....................#\n" +
            ".#.....................#\n" +
            ".#.....................#\n" +
            "........................#\n" +
            "###################......\n" +
            "#.....#.....#.....#....\n" +
            "#.....#.....#.....#....\n" +
            "#.....#.....#.....#....\n" +
            "###################......";
        assertEquals(expectedAscii, ascii);
    }

    @Test
    public void testCorruptionRejectionDataCell() {
        // Test that corrupting a data cell results in validation failure and decoding exception
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a data cell
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testCorruptionRejectionFinderPattern() {
        // Test that corrupting a finder pattern results in validation failure and decoding exception
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a cell in a finder pattern
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }
}