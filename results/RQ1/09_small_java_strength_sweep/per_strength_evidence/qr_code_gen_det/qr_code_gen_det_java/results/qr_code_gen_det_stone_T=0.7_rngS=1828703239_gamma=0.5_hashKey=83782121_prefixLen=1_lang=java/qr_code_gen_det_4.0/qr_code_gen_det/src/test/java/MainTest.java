import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMain_SmokeRun_ReturnsNormally() {
        Main.main(new String[]{});
    }

    @Test
    void testRoundTrip_EncoderDecoder_ReturnOriginalPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
    }

    @Test
    void testAsciiRendering_Stability_AndDimensions() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        String[] lines = asciiRendering.split("\n");

        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.');
            }
        }
    }

    @Test
    void testCorruption_RejectsModifiedDataBit() {
        String payload = "CHECK";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt one data bit
        matrix[2][2] = !matrix[2][2];
        assertFalse(Main.validate(matrix));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Invalid or corrupted matrix"));
    }

    @Test
    void testCorruption_RejectsModifiedFinderPattern() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt one finder pattern cell
        matrix[3][2] = !matrix[3][2];
        assertFalse(Main.validate(matrix));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Invalid or corrupted matrix"));
    }
}