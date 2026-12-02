import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        assertTrue(valid, "Matrix should be valid after encoding.");
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload.");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Check dimensions
        assertEquals(21 * 22, ascii.length(), "ASCII rendering should have 21 lines ending with newline.");

        // Check character set
        for (char c : ascii.toCharArray()) {
            assertTrue(c == '#' || c == '.' || c == '\n', "ASCII rendering should only contain '#', '.', and newline.");
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        for (int r = 0; r < 21; r++) {
            for (int c = 0; c < 21; c++) {
                if (!ModuleMatrix.isReserved(r, c)) {
                    matrix[r][c] = !matrix[r][c];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix should be invalid after corrupting a data bit.");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage(), "Detecting a corrupted matrix should throw IllegalArgumentException.");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after corrupting a finder pattern.");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage(), "Detecting a matrix with corrupted finder pattern should throw IllegalArgumentException.");
    }
}