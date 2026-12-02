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
        String asciiRendering = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        assertTrue(isValid, "Matrix should be valid after encoding");
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
        assertFalse(asciiRendering.isEmpty(), "ASCII rendering should not be empty");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit to introduce corruption
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (i >= 8 || j >= 8) { // Avoid flipping reserved cells
                    matrix[i][j] = !matrix[i][j];
                    break;
                }
            }
            if (matrix[i][0] != matrix[0][0]) {
                break;
            }
        }

        assertFalse(Main.validate(matrix), "Matrix should be invalid after data corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Exception should be thrown on invalid matrix");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell to introduce corruption
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder pattern corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Exception should be thrown on invalid matrix");
    }
}