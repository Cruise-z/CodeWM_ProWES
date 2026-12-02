import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test ensures that Main.main() runs without throwing exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertNotNull(ascii, "ASCII rendering should not be null");
        assertTrue(isValid, "Matrix validation should pass");
        assertEquals(payload, detectedPayload, "Detected payload should match original payload");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a data bit in the matrix
        matrix[1][1] = !matrix[1][1];

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        assertFalse(isValid, "Matrix validation should fail after data corruption");
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should indicate invalid matrix");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a cell in a finder pattern
        matrix[1][1] = !matrix[1][1];

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        assertFalse(isValid, "Matrix validation should fail after finder pattern corruption");
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should indicate invalid matrix");
    }
}