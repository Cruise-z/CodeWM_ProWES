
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
            assertEquals(21, line.length(), "Each line in ASCII rendering must have 21 characters");
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        // Flip a non-reserved data bit
        matrix[0][9] = !matrix[0][9];
        assertFalse(Main.validate(matrix), "Matrix with flipped data bit must be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message must not be null for invalid matrix");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Matrix with altered finder pattern must be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message must not be null for invalid matrix");
    }
}