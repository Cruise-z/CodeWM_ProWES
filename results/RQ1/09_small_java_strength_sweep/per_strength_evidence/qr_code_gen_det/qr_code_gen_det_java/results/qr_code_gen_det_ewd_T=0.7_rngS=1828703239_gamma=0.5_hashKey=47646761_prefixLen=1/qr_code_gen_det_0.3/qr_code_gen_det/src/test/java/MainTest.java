import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload, "Encoded and detected payload should match");

        String asciiRendering = Main.renderAscii(matrix);
        assertNotNull(asciiRendering, "ASCII rendering should not be null");
        assertEquals(21, asciiRendering.split("\n").length, "ASCII rendering should have 21 lines");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix should be valid after encoding and decoding");
    }

    @Test
    public void testCorruptionRejectionDataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one non-reserved data bit
        matrix[1][1] = !matrix[1][1];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix should be invalid after corrupting a data bit");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should indicate invalid matrix");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix should be invalid after corrupting a finder pattern");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should indicate invalid matrix");
    }
}