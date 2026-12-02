
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod_smokeRun() {
        // Call the main method and ensure it exits correctly without exceptions or side effects
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect_asciiRendering_andValidation() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String rendered = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedText = Main.detectPayload(matrix);

        // Check ASCII rendering dimensions and characters
        assertEquals(21, rendered.split("\n").length, "Matrix must render with 21 lines for 21-height.");
        for (String line : rendered.split("\n")) {
            assertEquals(21, line.length(), "Each line in ascii rendering must be 21 characters.");
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Ascii rendering must only contain '#' or '.' characters.");
            }
        }

        // Check validity assertion during roundtrip process
        assertTrue(valid, "Matrix must be marked as valid after successful encode and placement of data.");

        // Check that the detected plaintext must exactly match the provided payload
        assertEquals(payload, detectedText, "Detected text after encode and detection phases must exactly match.");
    }

    @Test
    public void testCorruptionRejection_whenDataBitFlipped_shouldValidateFalseDetectPayloadThrowsIllegalArgumentException() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random valid data bit in non-reserved cell
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!isReservedOrQuiet(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        // Check that the matrix validation post-data corruption should mark as invalid
        assertFalse(Main.validate(matrix), "Matrix must mark as invalid if any bit in data cells is corrupted.");

        // Check that the corruption should result in IllegalArgumentException during decode operation
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "DetectPayload should provide detailed error on why the matrix cannot be correctly decrypted.");
    }

    @Test
    public void testFinderCorruptionRejection_whenFinderAltered_shouldValidateFalseDetectPayloadThrowsIllegalArgumentException() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter some part of the TOP-LINE corner 7x7 QR code pattern finder pattern to introduce corruption
        for (int y = 0; y < 4; y++) {
            for (int x = 0; x < 4; x++) {
                matrix[y][x] = !matrix[y][x];
            }
        }

        // Check that the matrix validation post-finder corruption should mark as invalid
        assertFalse(Main.validate(matrix), "Matrix must mark as invalid if any part of the finding blocks gets damaged.");

        // Check that the corruption should result in IllegalArgumentException during decode operation
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "DetectPayload should provide detailed error on why the matrix cannot be correctly decrypted.");
    }

    // Package-private access method used internally
    private boolean isReservedOrQuiet(int y, int x) {
        // Check if cells is reserved or part of finder pattern's quiet zone as per QR code pattern rules
        return Math.abs(y % 7) < 9 && Math.abs(x % 7) < 9;
    }
}