
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with empty arguments
        Main.main(new String[]{});
        // This test ensures that Main.main runs without exceptions
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length);
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a data bit
        matrix[10][10] = !matrix[10][10];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "FINDER_CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}