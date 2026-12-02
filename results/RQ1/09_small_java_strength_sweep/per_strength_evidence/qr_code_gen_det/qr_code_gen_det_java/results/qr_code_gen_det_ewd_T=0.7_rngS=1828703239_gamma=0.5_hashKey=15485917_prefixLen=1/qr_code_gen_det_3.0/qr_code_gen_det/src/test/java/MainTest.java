import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main does not produce any side effects, we only check it runs successfully
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String detectedPayload = Main.detectPayload(matrix);
        
        assertTrue(Main.validate(matrix));
        assertEquals(fixture, detectedPayload);
    }

    @Test
    public void testAsciiRenderingStability() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        String asciiRender = Main.renderAscii(matrix);
        
        assertNotNull(asciiRender);
        assertEquals(21, asciiRender.split("\n").length); // 21 lines for a 21x21 matrix
        for (String line : asciiRender.split("\n")) {
            assertEquals(21, line.length()); // Each line should be 21 characters long
        }
    }

    @Test
    public void testCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        // Flip a non-reserved data bit (e.g., (8, 8) should be a data cell)
        matrix[8][8] = !matrix[8][8];
        
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    public void testFinderCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        // Alter a finder pattern cell (e.g., (1, 1) within top-left finder pattern)
        matrix[1][1] = !matrix[1][1];
        
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }
}