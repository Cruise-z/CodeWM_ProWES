import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with no arguments
        Main.main(new String[]{});
        // No assertion is needed since main should return normally without exceptions
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Payload should be correctly encoded and decoded");

        String asciiRendering = Main.renderAscii(matrix);
        assertNotNull(asciiRendering, "ASCII rendering should not be null");
        assertEquals(21, asciiRendering.split("\n").length, "ASCII rendering should have 21 lines");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix should be valid after encoding and decoding");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a data bit
        matrix[1][1] = !matrix[1][1];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix should be invalid after corrupting a data bit");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "detectPayload should throw IllegalArgumentException on invalid matrix");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a cell in the top-left finder pattern
        matrix[2][2] = !matrix[2][2];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix should be invalid after corrupting a finder pattern");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "detectPayload should throw IllegalArgumentException on invalid matrix");
    }
}