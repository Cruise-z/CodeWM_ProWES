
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
        assertTrue(isValid, "Matrix should be valid after encoding");
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
        assertFalse(ascii.isEmpty(), "ASCII rendering should not be empty");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one non-reserved data bit
        for (int y = 9; y < 15; y++) { // Avoid reserved cells
            for (int x = 9; x < 15; x++) {
                if (!isReserved(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        assertFalse(isValid, "Matrix should be invalid after data corruption");
        assertNotNull(exception.getMessage(), "Exception message should not be null");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[1][1] = !matrix[1][1]; // Inside top-left finder pattern

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        assertFalse(isValid, "Matrix should be invalid after finder pattern corruption");
        assertNotNull(exception.getMessage(), "Exception message should not be null");
    }

    private boolean isReserved(int x, int y) {
        return (x <= 8 && y <= 8) || (x <= 8 && y >= 14) || (x >= 14 && y <= 8);
    }
}