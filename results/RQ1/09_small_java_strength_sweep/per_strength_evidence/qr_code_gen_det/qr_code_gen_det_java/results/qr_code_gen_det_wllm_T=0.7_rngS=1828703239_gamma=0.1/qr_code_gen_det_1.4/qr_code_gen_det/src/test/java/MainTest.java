import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(isValid);
        assertEquals(payload, detectedPayload);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length);
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        matrix[0][8] = !matrix[0][8];

        boolean isValid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        assertFalse(isValid);
        assertNotNull(exception);
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        boolean isValid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        assertFalse(isValid);
        assertNotNull(exception);
    }
}