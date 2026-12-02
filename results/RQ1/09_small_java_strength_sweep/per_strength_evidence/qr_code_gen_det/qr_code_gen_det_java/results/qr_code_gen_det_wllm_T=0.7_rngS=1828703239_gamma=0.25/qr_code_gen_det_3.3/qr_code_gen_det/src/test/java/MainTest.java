
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and ensure it completes without exceptions
        Main.main(new String[]{});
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
        assertNotNull(ascii, "ASCII representation should not be null");
        assertFalse(ascii.isEmpty(), "ASCII representation should not be empty");
        assertEquals(21, ascii.split("\n").length, "ASCII representation should have exactly 21 lines");
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding");

        // Introduce a data bit corruption
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Matrix with corrupted data bit should be invalid");
    }

    @Test
    public void testFindersCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one of the finder patterns
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), 
                     "Detecting payload in a matrix with corrupted finder pattern should throw IllegalArgumentException");
    }
}