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
        assertTrue(isValid, "Matrix validation failed");
        assertEquals(payload, detectedPayload, "Detected payload does not match original");
        assertNotNull(ascii, "ASCII rendering is null");
        assertEquals(21, ascii.split("\n").length, "ASCII rendering has incorrect number of lines");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!isReserved(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                            "Corrupted matrix should be rejected");
                    // Restore the bit for further tests
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                if (isFinderCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                            "Corrupted finder pattern should be rejected");
                    // Restore the bit for further tests
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    private boolean isReserved(int x, int y) {
        return (x < 8 && y < 8) || (x < 8 && y >= 14) || (x >= 14 && y < 8);
    }

    private boolean isFinderCell(int x, int y) {
        return (x < 7 && y < 7);
    }
}