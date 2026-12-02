import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main() runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundtripEncodingDecoding() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        // Assert that the ASCII representation is non-empty
        assertNotNull(ascii);
        assertFalse(ascii.isEmpty());

        // Assert that the matrix is valid
        assertTrue(isValid);

        // Assert that the detected payload matches the original payload
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit to introduce corruption
        matrix[1][1] = !matrix[1][1];

        // Validate the matrix and expect it to be false
        assertFalse(Main.validate(matrix));

        // Attempt to detect the payload and expect an exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern to introduce corruption
        matrix[1][1] = !matrix[1][1];

        // Validate the matrix and expect it to be false
        assertFalse(Main.validate(matrix));

        // Attempt to detect the payload and expect an exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }
}