import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with no arguments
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
        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 lines");
    }

    @Test
    public void testValidateCorruptedMatrix() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip one non-reserved data bit to corrupt the matrix
        matrix[8][8] = !matrix[8][8];
        assertFalse(Main.validate(matrix), "Corrupted matrix should not be valid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detecting payload from corrupted matrix should throw IllegalArgumentException");
    }

    @Test
    public void testValidateFinderPatternCorruptedMatrix() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter one cell in the top-left finder pattern to corrupt the matrix
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should not be valid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detecting payload from matrix with corrupted finder pattern should throw IllegalArgumentException");
    }
}