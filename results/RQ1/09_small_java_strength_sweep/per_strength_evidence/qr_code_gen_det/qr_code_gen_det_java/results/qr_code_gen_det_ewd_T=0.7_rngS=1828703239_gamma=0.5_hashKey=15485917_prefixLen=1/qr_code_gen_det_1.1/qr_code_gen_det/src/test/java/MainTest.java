import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundTrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String asciiRender = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length, "Matrix height must be 21");
        for (boolean[] row : matrix) {
            assertEquals(21, row.length, "Matrix width must be 21");
        }
        assertTrue(isValid, "Matrix must be valid");
        assertEquals(fixture, detectedPayload, "Decoded payload must match original");
    }

    @Test
    public void testCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Flip a data bit
        matrix[0][0] = !matrix[0][0];

        boolean isValid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        assertFalse(isValid, "Matrix with flipped bit must not be valid");
        assertNotNull(exception, "Decoding a corrupted matrix must throw an exception");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Alter a finder pattern cell
        matrix[3][3] = !matrix[3][3];

        boolean isValid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        assertFalse(isValid, "Matrix with corrupted finder must not be valid");
        assertNotNull(exception, "Decoding a matrix with corrupted finder must throw an exception");
    }
}