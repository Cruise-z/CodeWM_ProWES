
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Ensures that the main method runs without exceptions or side effects.
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(qrMatrix);

        assertEquals(payload, detectedPayload, "Original payload must be equal to detected payload");
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(qrMatrix);

        assertNotNull(ascii, "Rendered ASCII must not be null");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII must have 21 lines");
    }

    @Test
    public void testDataOverflow() {
        // Generate a payload that is too large to fit in the matrix
        StringBuilder largePayloadBuilder = new StringBuilder();
        for (int i = 0; i < 96; i++) { // 96 characters, which is more than the matrix can hold
            largePayloadBuilder.append("A");
        }
        String largePayload = largePayloadBuilder.toString();

        assertThrows(IllegalArgumentException.class, () -> Main.encodeToMatrix(largePayload), "Data overflow must throw IllegalArgumentException");
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);

        assertTrue(Main.validate(qrMatrix), "Matrix must be valid after encoding");

        // Corrupt one data bit by flipping it
        qrMatrix[0][0] = !qrMatrix[0][0];

        assertFalse(Main.validate(qrMatrix), "Matrix with one flipped bit must be invalid");
    }

    @Test
    public void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);

        // Corrupt one finder pattern cell
        qrMatrix[0][0] = !qrMatrix[0][0];

        assertFalse(Main.validate(qrMatrix), "Matrix with corrupt finder pattern must be invalid");

        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(qrMatrix), "Matrix with corrupt finder pattern must throw IllegalArgumentException on detect");
    }
}