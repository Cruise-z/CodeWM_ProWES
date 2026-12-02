
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Verify that Main.main() runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        // Encode a sample payload and then decode it to ensure roundtrip correctness
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testRenderAsciiStability() {
        // Encode a sample payload and verify the ASCII rendering
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length);
        assertEquals(21, ascii.split("\n")[0].length());
    }

    @Test
    public void testDataCorruptionRejection() {
        // Encode a sample payload, corrupt a data bit, and verify validation fails
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a non-reserved data bit
        matrix[15][15] = !matrix[15][15];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        // Encode a sample payload, corrupt a finder pattern, and verify validation fails
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}