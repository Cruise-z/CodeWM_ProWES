import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with no arguments
        Main.main(new String[]{});
        // This test checks that Main.main completes without exceptions
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Payload should be correctly encoded and detected");

        String asciiRendering = Main.renderAscii(matrix);
        assertNotNull(asciiRendering, "ASCII rendering should not be null");
        assertEquals(21, asciiRendering.split("\n").length, "ASCII rendering should have 21 lines");
    }

    @Test
    public void testValidateWithCorruptedDataBit() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!(i < 7 && j < 7) && !(i < 7 && j >= 14) && !(i >= 14 && j < 7)) {
                    matrix[i][j] = !matrix[i][j];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix should be invalid after corrupting a data bit");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "detectPayload should throw IllegalArgumentException on invalid matrix");
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should indicate invalid matrix");
    }

    @Test
    public void testValidateWithCorruptedFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after corrupting a finder pattern");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "detectPayload should throw IllegalArgumentException on invalid matrix");
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should indicate invalid matrix");
    }
}