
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
        // Flip one non-reserved data bit
        matrix[1][1] = !matrix[1][1];
        assertFalse(Main.validate(matrix), "Matrix with corrupted data bit should not validate");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted data bit should throw exception on detect");
    }

    @Test
    public void testValidateFinderCorruptedMatrix() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should not validate");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted finder pattern should throw exception on detect");
    }
}