import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without exceptions or side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");

        String ascii = Main.renderAscii(matrix);
        assertTrue(ascii.length() == Main.MATRIX_SIZE * (Main.MATRIX_SIZE + 1), "ASCII representation should have correct dimensions");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix should be valid after encoding");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit to introduce corruption
        for (int row = 0; row < Main.MATRIX_SIZE; row++) {
            for (int col = 0; col < Main.MATRIX_SIZE; col++) {
                if (!new ModuleMatrix().isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix should be invalid after data cell corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detecting payload should throw exception on invalid matrix");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell to introduce corruption
        for (int r = 0; r < Main.FINDER_SIZE; r++) {
            for (int c = 0; c < Main.FINDER_SIZE; c++) {
                matrix[r][c] = !matrix[r][c];
                break;
            }
        }

        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder pattern corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detecting payload should throw exception on invalid matrix");
    }
}