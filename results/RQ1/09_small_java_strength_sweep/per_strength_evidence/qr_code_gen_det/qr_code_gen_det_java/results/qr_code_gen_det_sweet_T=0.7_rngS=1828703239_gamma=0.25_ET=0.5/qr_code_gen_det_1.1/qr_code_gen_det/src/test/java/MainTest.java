import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Roundtrip encode/detect should return the original payload");
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding");
    }

    @Test
    public void testASCIIRenderingStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length, "ASCII rendering should have 21 lines");
        for (String line : lines) {
            assertEquals(21, line.length(), "Each line should have 21 characters");
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Characters should be either '#' or '.'");
            }
        }
    }

    @Test
    public void testCorruptionRejectionDataCell() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a non-reserved data bit
        matrix[1][1] = !matrix[1][1];
        assertFalse(Main.validate(matrix), "Matrix should be invalid after corrupting a data bit");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "detectPayload should throw an exception on invalid matrix");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Matrix should be invalid after corrupting a finder pattern");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "detectPayload should throw an exception on invalid matrix");
    }
}