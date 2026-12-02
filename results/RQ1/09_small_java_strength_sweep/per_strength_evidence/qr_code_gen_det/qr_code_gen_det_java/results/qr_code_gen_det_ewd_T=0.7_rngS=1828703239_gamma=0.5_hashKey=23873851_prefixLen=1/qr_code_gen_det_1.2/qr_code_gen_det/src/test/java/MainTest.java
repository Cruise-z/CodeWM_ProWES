import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main() executes without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        // Assertions for roundtrip test
        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(isValid);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Assertions for ASCII rendering stability
        assertEquals(21, ascii.split("\n").length);
        assertEquals(21 * 21, ascii.replace("\n", "").length());
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int row = 5; // Example data cell row
        int col = 5; // Example data cell column

        // Flip a data bit
        matrix[row][col] = !matrix[row][col];

        boolean isValid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        // Assertions for data cell corruption rejection
        assertFalse(isValid);
        assertNotNull(exception);
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int row = 0; // Top-left finder pattern row
        int col = 0; // Top-left finder pattern column

        // Alter a finder pattern cell
        matrix[row + 3][col + 3] = !matrix[row + 3][col + 3];

        boolean isValid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        // Assertions for finder corruption rejection
        assertFalse(isValid);
        assertNotNull(exception);
    }
}