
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
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "ASCII rendering should not be null");
        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 lines for a 21x21 matrix");
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Encoded matrix should be valid");

        // Corrupt one bit in a data cell
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Corrupted matrix should be invalid");
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one bit in a data cell
        matrix[0][0] = !matrix[0][0];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detecting payload from a corrupted matrix should throw an exception");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one cell in a finder pattern
        matrix[0][0] = !matrix[0][0];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detecting payload from a matrix with corrupted finder pattern should throw an exception");
    }
}