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

        // Assertions for ASCII rendering
        assertEquals(21, ascii.split("\n").length);
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testCorruptionRejectionDataCell() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        matrix[5][5] = !matrix[5][5]; // Flip a data cell

        boolean isValid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        // Assertions for data cell corruption
        assertFalse(isValid);
        assertNotNull(exception);
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "FINDER_CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        matrix[1][1] = !matrix[1][1]; // Flip a cell in the top-left finder pattern

        boolean isValid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        // Assertions for finder pattern corruption
        assertFalse(isValid);
        assertNotNull(exception);
    }
}