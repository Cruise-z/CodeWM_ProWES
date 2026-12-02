
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Verify that Main.main() runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayloadRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Original payload must match detected payload after encode and decode");
    }

    @Test
    public void testAsciiRenderingStability() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII must not be null");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII must have 21 lines for a 21x21 matrix");
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length(), "Each line in ASCII rendering must be 21 characters long");
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        // Flip a non-reserved data bit
        matrix[0][9] = !matrix[0][9];
        assertFalse(Main.validate(matrix), "Matrix with flipped data bit must be invalid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with flipped data bit must throw on detectPayload");
    }

    @Test
    public void testFinderCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Matrix with altered finder pattern must be invalid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with altered finder pattern must throw on detectPayload");
    }
}