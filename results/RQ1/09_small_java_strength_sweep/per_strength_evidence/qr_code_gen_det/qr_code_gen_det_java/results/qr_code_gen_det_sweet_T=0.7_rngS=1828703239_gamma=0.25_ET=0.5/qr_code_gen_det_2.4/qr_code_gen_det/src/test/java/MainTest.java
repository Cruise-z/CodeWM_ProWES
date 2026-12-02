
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
        assertEquals(payload, detectedPayload, "Encoded and detected payload should match");
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "ASCII representation should not be null");
        assertFalse(ascii.isEmpty(), "ASCII representation should not be empty");
        assertEquals(21, ascii.split("\n").length, "ASCII representation should have 21 lines");
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding");

        // Corrupt the matrix by flipping a bit
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Matrix should be invalid after corruption");
    }

    @Test
    public void testDetectorWithCorruptedFinder() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one of the finder patterns
        matrix[0][0] = !matrix[0][0];

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detecting payload from corrupted matrix should throw IllegalArgumentException");
    }

    @Test
    public void testDetectorWithDataCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one of the data bits
        matrix[10][10] = !matrix[10][10];

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detecting payload from corrupted matrix should throw IllegalArgumentException");
    }
}