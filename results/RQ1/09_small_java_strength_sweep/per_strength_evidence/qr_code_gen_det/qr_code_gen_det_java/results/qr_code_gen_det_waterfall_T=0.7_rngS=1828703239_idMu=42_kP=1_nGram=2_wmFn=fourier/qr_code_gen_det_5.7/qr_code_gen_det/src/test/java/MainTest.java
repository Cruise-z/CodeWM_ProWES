import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main.main does not perform any assertions or produce output, we simply call it
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(originalPayload, decodedPayload);
    }

    @Test
    public void testAsciiRenderingStability() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        String ascii = Main.renderAscii(matrix);
        // Expected output based on the deterministic encoding and rendering process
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
            ".#.....................#\n" +
            ".#.....................#\n" +
            ".#.....................#\n" +
            ".#.....................#\n" +
            ".#.....................#\n" +
            ".#.....................#\n" +
            ".#.....................#\n" +
            "###################......";
        assertEquals(expectedAscii, ascii);
    }

    @Test
    public void testCorruptionRejectionDataBit() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        
        // Flip a data bit
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testCorruptionRejectionFinderPattern() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}