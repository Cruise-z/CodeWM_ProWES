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
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(valid);
        assertEquals(payload, detectedPayload);
        assertFalse(ascii.isEmpty());
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!ModuleMatrix.isReserved(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    assertThrows(IllegalArgumentException.class, () -> Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Revert the change to test other bits
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                // Top-left finder pattern
                matrix[y][x] = !matrix[y][x];
                assertThrows(IllegalArgumentException.class, () -> Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Revert the change
                matrix[y][x] = !matrix[y][x];

                // Top-right finder pattern
                matrix[y][21 - 7 + x] = !matrix[y][21 - 7 + x];
                assertThrows(IllegalArgumentException.class, () -> Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Revert the change
                matrix[y][21 - 7 + x] = !matrix[y][21 - 7 + x];

                // Bottom-left finder pattern
                matrix[21 - 7 + y][x] = !matrix[21 - 7 + y][x];
                assertThrows(IllegalArgumentException.class, () -> Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Revert the change
                matrix[21 - 7 + y][x] = !matrix[21 - 7 + y][x];
            }
        }
    }
}