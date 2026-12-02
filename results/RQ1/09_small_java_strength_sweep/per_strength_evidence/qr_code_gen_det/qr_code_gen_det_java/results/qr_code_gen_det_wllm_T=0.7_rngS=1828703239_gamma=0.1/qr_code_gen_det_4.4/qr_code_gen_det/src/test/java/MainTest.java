
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Verify that Main.main() runs without exceptions or side effects.
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayloadRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Original payload must match detected payload after encode and decode.");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII must not be null.");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII must have 21 lines for a 21x21 matrix.");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a random data bit - choosing bit at position 42 as an example
        if (matrix[0].length > 42) {
            matrix[0][42] = !matrix[0][42];
        } else {
            fail("Matrix does not have enough bits to corrupt in this test case.");
        }

        assertFalse(Main.validate(matrix), "Matrix with corrupt data bit must not validate.");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupt data bit must throw IllegalArgumentException on detect.");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Corrupt one of the finder pattern bits - choosing bit at position (2,2) of top-left finder pattern.
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix), "Matrix with corrupt finder pattern must not validate.");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupt finder pattern must throw IllegalArgumentException on detect.");
    }
}