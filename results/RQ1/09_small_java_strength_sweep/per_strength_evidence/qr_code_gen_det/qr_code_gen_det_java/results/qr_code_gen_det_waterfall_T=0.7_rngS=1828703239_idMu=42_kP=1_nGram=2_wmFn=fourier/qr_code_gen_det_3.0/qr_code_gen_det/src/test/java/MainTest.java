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
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length);
    }

    @Test
    public void testCorruptionRejectionDataBit() {
        // Test corruption rejection by flipping a data bit
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        matrix[1][1] = !matrix[1][1]; // Flip a data bit
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception);
    }

    @Test
    public void testCorruptionRejectionFinderPattern() {
        // Test corruption rejection by altering a finder pattern cell
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        matrix[0][0] = !matrix[0][0]; // Alter a finder pattern cell
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception);
    }
}