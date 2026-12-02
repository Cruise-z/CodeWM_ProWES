import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test simply calls the main method to ensure it runs without exceptions
        Main.main(new String[]{});
        assertTrue(true, "Main method should run without exceptions");
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Validate the matrix
        assertTrue(Main.validate(matrix), "Matrix validation should pass");

        // Render to ASCII for stability
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII should have 21 rows");

        // Detect payload and compare with original
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(originalPayload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Introduce a corruption in one data cell
        matrix[11][11] = !matrix[11][11];

        // Validate the matrix should fail
        assertFalse(Main.validate(matrix), "Matrix validation should fail after corruption");

        // Attempting to detect payload should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Matrix validation failed", exception.getMessage(), "Expected validation failure message");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Introduce a corruption in the finder pattern
        matrix[2][2] = !matrix[2][2];

        // Validate the matrix should fail
        assertFalse(Main.validate(matrix), "Matrix validation should fail after corruption");

        // Attempting to detect payload should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Matrix validation failed", exception.getMessage(), "Expected validation failure message");
    }
}