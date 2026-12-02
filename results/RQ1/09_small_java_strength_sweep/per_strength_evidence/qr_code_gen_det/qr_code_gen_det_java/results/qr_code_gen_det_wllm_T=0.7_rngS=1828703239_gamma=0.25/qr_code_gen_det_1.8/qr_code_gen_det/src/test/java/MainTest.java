
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and ensure it returns without exceptions or side effects
        Main.main(new String[0]);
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

        assertNotNull(ascii, "Rendered ASCII should not be null");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII should have 21 lines");

        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length(), "Each line in ASCII representation should have 21 characters");
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Each character in ASCII representation should be either '#' or '.'");
            }
        }
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        assertTrue(Main.validate(matrix), "Valid matrix should pass validation");

        // Flip a data bit to introduce corruption
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with corrupted data bit should fail validation");
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit to introduce corruption
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with corrupted data bit should fail validation");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Detecting payload from corrupted matrix should throw IllegalArgumentException with message 'Invalid matrix'");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should fail validation");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Detecting payload from corrupted matrix should throw IllegalArgumentException with message 'Invalid matrix'");
    }
}