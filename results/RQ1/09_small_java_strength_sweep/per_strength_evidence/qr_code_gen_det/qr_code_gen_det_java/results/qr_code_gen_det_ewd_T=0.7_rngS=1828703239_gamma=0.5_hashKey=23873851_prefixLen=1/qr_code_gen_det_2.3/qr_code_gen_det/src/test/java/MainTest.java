import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test ensures that Main.main() executes without throwing exceptions
        Main.main(new String[0]); // No arguments needed
    }

    @Test
    public void testRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertNotNull(ascii, "ASCII rendering should not be null");
        assertTrue(isValid, "Matrix should be valid");
        assertEquals(payload, detectedPayload, "Detected payload should match original payload");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip one data bit
        matrix[1][1] = !matrix[1][1];

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        assertFalse(isValid, "Matrix should be invalid after data corruption");
        assertEquals("Invalid matrix.", exception.getMessage(), "Exception message should match expected message");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter one cell in a finder pattern
        matrix[2][2] = !matrix[2][2];

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        assertFalse(isValid, "Matrix should be invalid after finder pattern corruption");
        assertEquals("Invalid matrix.", exception.getMessage(), "Exception message should match expected message");
    }
}