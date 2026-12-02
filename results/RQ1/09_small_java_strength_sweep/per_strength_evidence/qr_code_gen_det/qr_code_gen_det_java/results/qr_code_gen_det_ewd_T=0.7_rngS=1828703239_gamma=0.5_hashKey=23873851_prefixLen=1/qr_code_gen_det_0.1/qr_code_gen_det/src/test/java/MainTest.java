import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without throwing exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21 * 22, ascii.length(), "ASCII rendering should have 21 lines of 21 characters each plus newlines");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Encoded matrix should be valid");

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit (ensure we don't flip a reserved cell)
        for (int row = 7; row < 14; row++) {
            for (int col = 7; col < 14; col++) {
                matrix[row][col] = !matrix[row][col];
                break;
            }
            break;
        }

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix with flipped data bit should be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Decoding invalid matrix should throw IllegalArgumentException with message 'Invalid matrix'");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell (top-left corner)
        matrix[1][1] = !matrix[1][1];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix with altered finder pattern should be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Decoding invalid matrix should throw IllegalArgumentException with message 'Invalid matrix'");
    }
}