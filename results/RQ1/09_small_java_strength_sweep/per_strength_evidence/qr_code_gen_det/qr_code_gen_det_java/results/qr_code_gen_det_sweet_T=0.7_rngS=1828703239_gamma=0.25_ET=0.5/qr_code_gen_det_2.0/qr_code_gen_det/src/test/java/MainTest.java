
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertNotNull(ascii, "ASCII rendering should not be null");
        assertEquals(21 * 22, ascii.length(), "ASCII rendering should have 21 lines with newline");
        assertTrue(valid, "Matrix should be valid after encoding and placement");
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix), "Matrix should be invalid after data corruption");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should fail on corrupted matrix");
                    // Restore the bit for next iteration
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one finder pattern cell
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix), "Matrix should be invalid after finder corruption");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should fail on corrupted matrix");
                // Restore the bit for next iteration
                matrix[y][x] = !matrix[y][x];
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        // Check if the cell is reserved for finder patterns or quiet zones
        return (row < 9 && col < 9) || (row < 9 && col > 11) || (row > 11 && col < 9);
    }
}