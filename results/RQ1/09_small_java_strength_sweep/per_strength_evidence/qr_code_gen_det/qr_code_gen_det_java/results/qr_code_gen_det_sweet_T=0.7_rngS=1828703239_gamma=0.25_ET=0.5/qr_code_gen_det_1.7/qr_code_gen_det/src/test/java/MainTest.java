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

        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        assertTrue(valid, "Matrix should be valid after encoding.");
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload.");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit in the matrix
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!isReservedCell(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted data bit should be rejected.");
                    // Restore the bit for further tests
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one of the finder patterns
        for (int y = -1; y <= 7; y++) {
            for (int x = -1; x <= 7; x++) {
                matrix[0 + y][0 + x] = !matrix[0 + y][0 + x];
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted finder pattern should be rejected.");
                // Restore the bit for further tests
                matrix[0 + y][0 + x] = !matrix[0 + y][0 + x];
            }
        }

        for (int y = -1; y <= 7; y++) {
            for (int x = -1; x <= 7; x++) {
                matrix[0 + y][14 + x] = !matrix[0 + y][14 + x];
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted finder pattern should be rejected.");
                // Restore the bit for further tests
                matrix[0 + y][14 + x] = !matrix[0 + y][14 + x];
            }
        }

        for (int y = -1; y <= 7; y++) {
            for (int x = -1; x <= 7; x++) {
                matrix[14 + y][0 + x] = !matrix[14 + y][0 + x];
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted finder pattern should be rejected.");
                // Restore the bit for further tests
                matrix[14 + y][0 + x] = !matrix[14 + y][0 + x];
            }
        }
    }

    private boolean isReservedCell(int x, int y) {
        return (x < 9 && y < 9) || (x > 11 && y < 9) || (x < 9 && y > 11);
    }
}