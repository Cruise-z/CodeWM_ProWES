import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main.main has no side effects and returns immediately, we just check it doesn't throw.
    }

    @Test
    public void testRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(valid, "Matrix should be valid after encoding");
        assertEquals(payload, detectedPayload, "Decoded payload should match original");

        // Check ASCII rendering dimensions and some expected characters
        assertNotNull(asciiRender);
        assertEquals(21, asciiRender.split("\n").length, "ASCII rendering should have 21 lines");
    }

    @Test
    public void testCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip one data bit
        matrix[0][0] = !matrix[0][0];

        boolean valid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        assertFalse(valid, "Matrix should be invalid after corrupting a data bit");
        assertNotNull(exception, "Decoding a corrupted matrix should throw IllegalArgumentException");
    }

    @Test
    public void testFinderCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        boolean valid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        assertFalse(valid, "Matrix should be invalid after altering a finder pattern");
        assertNotNull(exception, "Decoding a matrix with corrupted finder pattern should throw IllegalArgumentException");
    }
}