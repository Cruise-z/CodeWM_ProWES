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
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Payload should match after encode and detect");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII should not be null");
        assertEquals(Main.MATRIX_SIZE * (Main.MATRIX_SIZE + 1), ascii.length(), "Rendered ASCII should have correct size");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix should be valid after encode");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        for (int y = 0; y < Main.MATRIX_SIZE; y++) {
            for (int x = 0; x < Main.MATRIX_SIZE; x++) {
                if (!new ModuleMatrix().isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix with corrupted data should be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message should not be null");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message should not be null");
    }

    // Nested helper class to access package-private ModuleMatrix
    static class ModuleMatrix extends Main.ModuleMatrix {}
}