
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and verify it completes without exceptions
        Main.main(new String[] {});
        // No assertions needed as the main method itself should have assertions for testing
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertNotNull(matrix, "Matrix should not be null.");

        String renderedMatrix = Main.renderAscii(matrix);
        assertEquals(21, renderedMatrix.split("\n").length, "Rendered matrix should have 21 lines.");
        for (String line : renderedMatrix.split("\n")) {
            assertEquals(21, line.length(), "Each line should have 21 characters.");
        }
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding.");

        // Testing with an invalid finder pattern
        matrix[0][0] = !matrix[0][0]; // Flip corner of top-left finder pattern
        assertFalse(Main.validate(matrix), "Matrix should be invalid after tampering with the finder pattern.");
    }

    @Test
    public void testDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertEquals(payload, Main.detectPayload(matrix), "Detected payload should match the original payload.");

        // Testing with corrupted data cell
        matrix[8][0] = !matrix[8][0]; // Flip a random data cell
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception, "Detect payload should throw an exception on corruption.");
    }

    @Test
    public void testFindercorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Testing with corrupted finder pattern
        matrix[0][0] = !matrix[0][0]; // Flip corner of top-left finder pattern
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception, "Detect payload should throw an exception on finder corruption.");
    }
}