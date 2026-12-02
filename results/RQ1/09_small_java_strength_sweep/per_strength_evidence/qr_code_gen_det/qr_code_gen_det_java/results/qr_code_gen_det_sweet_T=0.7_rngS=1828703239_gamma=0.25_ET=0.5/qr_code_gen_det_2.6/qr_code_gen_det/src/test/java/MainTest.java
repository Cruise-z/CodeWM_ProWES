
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
        assertNotNull(ascii);
        assertEquals(21 * 22, ascii.length(), "Matrix ASCII representation must be 21 lines with newline");

        boolean valid = Main.validate(matrix);
        assertTrue(valid, "Matrix must be valid after encoding");

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload must match the original payload");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit in a non-reserved cell
        for (int y = 8; y < Main.ModuleMatrix.MATRIX_SIZE; y++) {
            for (int x = 8; x < Main.ModuleMatrix.MATRIX_SIZE; x++) {
                if (!isReserved(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix must be invalid after data corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception must have a message");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in a finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix must be invalid after finder corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception must have a message");
    }

    private boolean isReserved(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col > Main.ModuleMatrix.MATRIX_SIZE - 8) || (row > Main.ModuleMatrix.MATRIX_SIZE - 8 && col < 8);
    }
}