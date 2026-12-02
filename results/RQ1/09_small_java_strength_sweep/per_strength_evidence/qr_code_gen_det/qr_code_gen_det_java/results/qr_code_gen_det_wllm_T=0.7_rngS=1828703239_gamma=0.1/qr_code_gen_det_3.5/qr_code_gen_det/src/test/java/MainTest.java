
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
        for (int i = 0; i < 256; i++) {
            largePayloadBuilder.append("A");
        }
        String largePayload = largePayloadBuilder.toString();

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.encodeToMatrix(largePayload);
        });

        assertEquals("Data overflow", exception.getMessage(), "Should throw IllegalArgumentException for data overflow");
    }

    @Test
    public void testValidateMatrixWithCorruptedData() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);

        // Corrupt one data bit
        qrMatrix[15][15] = !qrMatrix[15][15];

        assertFalse(Main.validate(qrMatrix), "Matrix with corrupted data bit should not be valid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(qrMatrix);
        });

        assertEquals("Invalid matrix", exception.getMessage(), "Should throw IllegalArgumentException for invalid matrix");
    }

    @Test
    public void testValidateMatrixWithCorruptedFinderPattern() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);

        // Corrupt one cell in a finder pattern
        qrMatrix[0][0] = !qrMatrix[0][0];

        assertFalse(Main.validate(qrMatrix), "Matrix with corrupted finder pattern should not be valid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(qrMatrix);
        });

        assertEquals("Invalid matrix", exception.getMessage(), "Should throw IllegalArgumentException for invalid matrix");
    }
}