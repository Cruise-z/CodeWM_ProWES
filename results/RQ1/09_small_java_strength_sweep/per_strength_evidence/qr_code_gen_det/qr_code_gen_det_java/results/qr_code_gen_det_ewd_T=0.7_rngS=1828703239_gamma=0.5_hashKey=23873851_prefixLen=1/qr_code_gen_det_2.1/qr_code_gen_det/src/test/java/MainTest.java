import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test ensures that Main.main() runs without throwing exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundtripEncodingDecoding() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        // Assertions for roundtrip test
        assertNotNull(ascii, "ASCII rendering should not be null");
        assertTrue(isValid, "Matrix validation should pass");
        assertEquals(payload, detectedPayload, "Detected payload should match original payload");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a non-reserved data bit to corrupt the matrix
        matrix[1][1] = !matrix[1][1];

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        // Assertions for data cell corruption test
        assertFalse(isValid, "Matrix validation should fail after corruption");
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should match");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Corrupt a finder pattern cell
        matrix[2][2] = !matrix[2][2];

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        // Assertions for finder pattern corruption test
        assertFalse(isValid, "Matrix validation should fail after finder pattern corruption");
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should match");
    }
}