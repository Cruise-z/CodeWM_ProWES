import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main runs without throwing exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String rendered = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertNotNull(rendered);
        assertTrue(isValid);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "WORLD";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Check dimensions
        assertEquals(21 * 21 + 20, ascii.length()); // 21 lines of 21 characters each + 20 newline characters

        // Check content (basic test)
        assertTrue(ascii.contains("#"));
        assertTrue(ascii.contains("."));
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        matrix[10][10] = !matrix[10][10];

        // Validate should fail
        assertFalse(Main.validate(matrix));

        // Detection should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "QR";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[2][2] = !matrix[2][2];

        // Validate should fail
        assertFalse(Main.validate(matrix));

        // Detection should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}