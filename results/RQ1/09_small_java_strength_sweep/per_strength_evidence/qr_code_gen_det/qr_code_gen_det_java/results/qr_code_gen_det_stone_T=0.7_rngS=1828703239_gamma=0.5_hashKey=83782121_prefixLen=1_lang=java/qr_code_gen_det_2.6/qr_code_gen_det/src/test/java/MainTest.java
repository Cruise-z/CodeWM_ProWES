import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Call the main method and expect it to run without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTripEncodingDetection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Validate the generated matrix
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding");

        // Render the matrix to ASCII and verify dimensions and characters
        String rendered = Main.renderAscii(matrix);
        assertEquals(21 * 22, rendered.length(), "ASCII render should have 21 lines of 21 characters each plus newlines");
        assertTrue(rendered.contains("HELLO"), "ASCII render should contain the original payload");

        // Detect the payload back from the matrix
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a data cell
        matrix[3][3] = !matrix[3][3];

        // Validate the corrupted matrix
        assertFalse(Main.validate(matrix), "Corrupted matrix should not be valid");

        // Detect payload from corrupted matrix
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a finder pattern cell
        matrix[3][3] = !matrix[3][3];

        // Validate the corrupted matrix
        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should not be valid");

        // Detect payload from matrix with corrupted finder pattern
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}