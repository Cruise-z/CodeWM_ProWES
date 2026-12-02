import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMainSmoke() {
        // Call the main method and expect it to run without exceptions
        Main.main(new String[]{});
    }

    @Test
    void testEncodeDetectRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
    }

    @Test
    void testDataBitCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt one data bit
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt one cell in the top-left finder pattern
        matrix[3][3] = !matrix[3][3];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        String asciiRendering = Main.renderAscii(matrix);
        
        // Validate the size
        String[] lines = asciiRendering.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
        }
        
        // Validate content: should only contain '#' and '.'
        for (char c : asciiRendering.toCharArray()) {
            assertTrue(c == '#' || c == '.' || c == '\n');
        }
    }
}