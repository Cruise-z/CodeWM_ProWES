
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
        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 lines");
    }

    @Test
    public void testValidateCorruptedMatrix() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Corrupt one data bit
        matrix[10][10] = !matrix[10][10];
        assertFalse(Main.validate(matrix), "Corrupted matrix should not validate");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Corrupted matrix should throw exception on detection");
    }

    @Test
    public void testValidateFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Corrupt one cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should not validate");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted finder pattern should throw exception on detection");
    }
}