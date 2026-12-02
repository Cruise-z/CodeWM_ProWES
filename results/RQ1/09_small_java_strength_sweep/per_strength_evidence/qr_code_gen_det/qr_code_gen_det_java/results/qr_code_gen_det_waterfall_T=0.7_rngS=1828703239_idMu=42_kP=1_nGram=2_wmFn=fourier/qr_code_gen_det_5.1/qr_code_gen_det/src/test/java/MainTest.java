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
        // Expected output based on the pattern and data placement logic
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
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        
        // Flip a data cell that is not in a reserved area
        // For example, flip the first data cell (0, 7)
        matrix[0][7] = !matrix[0][7];
        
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
        
        // Alter a cell in the top-left finder pattern
        // For example, change a black cell to white
        matrix[2][2] = false;
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}