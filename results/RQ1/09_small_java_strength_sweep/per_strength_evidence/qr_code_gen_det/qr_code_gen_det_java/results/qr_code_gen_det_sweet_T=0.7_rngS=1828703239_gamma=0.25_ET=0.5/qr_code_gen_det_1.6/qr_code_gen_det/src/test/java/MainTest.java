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

        assertNotNull(ascii);
        assertEquals(21 * 22, ascii.length()); // 21 lines of 21 characters each plus 21 newlines
        assertTrue(valid);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit in the matrix
        for (int r = 0; r < 21; r++) {
            for (int c = 0; c < 21; c++) {
                if (!ModuleMatrix.isReserved(r, c)) {
                    matrix[r][c] = !matrix[r][c];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertFalse(Main.validate(matrix));
                    // Restore the bit to continue checking other bits
                    matrix[r][c] = !matrix[r][c];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertFalse(Main.validate(matrix));

        // Restore the bit to check the top-right finder pattern
        matrix[0][0] = !matrix[0][0];
        matrix[0][14] = !matrix[0][14];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertFalse(Main.validate(matrix));

        // Restore the bit to check the bottom-left finder pattern
        matrix[0][14] = !matrix[0][14];
        matrix[14][0] = !matrix[14][0];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertFalse(Main.validate(matrix));
    }
}