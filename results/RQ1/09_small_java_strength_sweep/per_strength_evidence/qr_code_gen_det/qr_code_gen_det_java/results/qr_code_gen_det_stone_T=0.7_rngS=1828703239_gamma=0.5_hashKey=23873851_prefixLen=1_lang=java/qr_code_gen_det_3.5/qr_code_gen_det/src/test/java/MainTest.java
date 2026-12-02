import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain_smokeRun() {
        // This test ensures that Main.main() can run without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip_encodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        // Verify ASCII rendering dimensions
        String[] lines = ascii.split("\n");
        assertEquals(Main.MATRIX_SIZE, lines.length);
        for (String line : lines) {
            assertEquals(Main.MATRIX_SIZE, line.length());
        }

        // Verify matrix validity and payload detection
        assertTrue(valid);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testCorruption_dataCellFlipped() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a data cell (ensure not a reserved cell)
        matrix[1][1] = !matrix[1][1];

        boolean valid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        // Verify matrix is invalid and payload detection throws exception
        assertFalse(valid);
        assertNotNull(exception);
    }

    @Test
    public void testCorruption_finderPatternAltered() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a cell in a finder pattern
        matrix[2][2] = !matrix[2][2];

        boolean valid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        // Verify matrix is invalid and payload detection throws exception
        assertFalse(valid);
        assertNotNull(exception);
    }
}