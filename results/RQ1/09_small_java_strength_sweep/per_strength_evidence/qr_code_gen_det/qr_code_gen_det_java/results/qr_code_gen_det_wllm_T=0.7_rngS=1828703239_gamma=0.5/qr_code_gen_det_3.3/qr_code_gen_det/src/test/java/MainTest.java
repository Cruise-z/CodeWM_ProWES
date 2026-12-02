
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures Main.main runs without exceptions or side effects
        Main.main(new String[0]);
        // No assertion needed as the method should simply execute without errors
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix), "Matrix validation failed");
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload, "Decoded payload does not match the original");
        assertEquals(21, renderedMatrix.split("\\R").length, "Rendered ASCII does not have 21 lines");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random data bit (avoiding finder patterns and quiet zones)
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!isFinderOrReserved(y, x) && !isQuietZoneCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix validation should fail after data bit corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage(), "Incorrect exception message on detectPayload");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the top-left finder pattern
        for (int dy = 0; dy < 7; dy++) {
            for (int dx = 0; dx < 7; dx++) {
                matrix[dy][dx] = !matrix[dy][dx];
            }
        }

        assertFalse(Main.validate(matrix), "Matrix validation should fail after finder pattern corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage(), "Incorrect exception message on detectPayload");
    }

    private boolean isFinderOrReserved(int y, int x) {
        return (y < 7 && x < 7) || (y < 7 && x >= 14) || (y >= 14 && x < 7);
    }

    private boolean isQuietZoneCell(int y, int x) {
        return (y < 9 && x < 9) || (y < 9 && x >= 12) || (y >= 12 && x < 9);
    }
}