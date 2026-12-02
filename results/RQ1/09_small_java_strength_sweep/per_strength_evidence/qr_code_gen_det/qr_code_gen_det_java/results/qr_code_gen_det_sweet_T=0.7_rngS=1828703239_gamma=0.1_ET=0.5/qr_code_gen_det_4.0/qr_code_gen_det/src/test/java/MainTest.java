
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
        // Encode a sample payload and then decode it to verify roundtrip correctness
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testRenderAscii() {
        // Encode a sample payload, render it to ASCII, and verify the output format
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length); // 21 lines for 21x21 matrix
    }

    @Test
    public void testValidateMatrixWithCorruptedDataBit() {
        // Encode a sample payload, corrupt a data bit, and verify validation failure
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a random data bit (excluding reserved cells)
        for (int r = 9; r < 21; r++) {
            for (int c = 9; c < 21; c++) {
                matrix[r][c] = !matrix[r][c];
                assertFalse(Main.validate(matrix));
                // Restore the bit for the next iteration
                matrix[r][c] = !matrix[r][c];
            }
        }
    }

    @Test
    public void testValidateMatrixWithCorruptedFinderPattern() {
        // Encode a sample payload, corrupt a finder pattern bit, and verify validation failure
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a bit in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix));
    }
}