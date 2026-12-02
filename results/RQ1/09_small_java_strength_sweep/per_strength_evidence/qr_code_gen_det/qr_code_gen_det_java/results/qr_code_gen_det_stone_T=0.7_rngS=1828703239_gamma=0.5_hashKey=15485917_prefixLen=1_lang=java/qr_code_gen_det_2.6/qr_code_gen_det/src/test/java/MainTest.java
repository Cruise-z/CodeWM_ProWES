import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure main runs without throwing exceptions
        Main.main(new String[]{});
        assertTrue(true);  // If main completes without exception, test passes
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21 * 21 + 21, ascii.length());  // 21 rows with newline characters

        boolean valid = Main.validate(matrix);
        assertTrue(valid, "Matrix validation failed");

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixture, detectedPayload, "Payload mismatch after detection");
    }

    @Test
    public void testCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip a non-reserved data bit (e.g., position (1, 1))
        matrix[1][1] = !matrix[1][1];

        boolean valid = Main.validate(matrix);
        assertFalse(valid, "Matrix validation should have failed due to bit corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Expected exception message for corrupted matrix");
    }

    @Test
    public void testFinderCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Alter a finder pattern cell (e.g., position (1, 1) in the top-left finder)
        matrix[1][1] = !matrix[1][1];

        boolean valid = Main.validate(matrix);
        assertFalse(valid, "Matrix validation should have failed due to finder pattern corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Expected exception message for finder pattern corruption");
    }
}