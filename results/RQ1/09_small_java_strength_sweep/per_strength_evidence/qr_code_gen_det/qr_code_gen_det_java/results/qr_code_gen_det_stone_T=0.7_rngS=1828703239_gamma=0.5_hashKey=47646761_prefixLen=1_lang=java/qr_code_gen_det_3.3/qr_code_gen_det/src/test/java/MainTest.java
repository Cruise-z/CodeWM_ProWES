import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main completes without exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(420, ascii.length(), "ASCII rendering should have 21 lines, each line 20 chars long plus newline");
        assertTrue(isValid, "Encoded matrix should be valid");
        assertEquals(payload, detectedPayload, "Decoded payload should match the original");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        int flippedIndex = 53; // Ensure this index points to a non-reserved cell
        matrix[flippedIndex / 21][flippedIndex % 21] = !matrix[flippedIndex / 21][flippedIndex % 21];

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        assertFalse(isValid, "Matrix with flipped data bit should be invalid");
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should indicate invalid matrix");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        matrix[3][3] = !matrix[3][3];

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        assertFalse(isValid, "Matrix with altered finder pattern should be invalid");
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should indicate invalid matrix");
    }
}