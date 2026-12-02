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
        String rendered = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(rendered.contains("#")); // Ensure there are some black cells
        assertTrue(rendered.contains(".")); // Ensure there are some white cells
        assertEquals(21, rendered.split("\n").length); // Ensure 21 lines
        assertTrue(valid);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip one non-reserved data bit
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!isReserved(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit to original
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                // Top-left finder
                matrix[y][x] = !matrix[y][x];
                assertThrows(IllegalArgumentException.class, () -> Main.validate(matrix));
                // Restore the bit to original
                matrix[y][x] = !matrix[y][x];

                // Top-right finder
                matrix[y][21 - 7 + x] = !matrix[y][21 - 7 + x];
                assertThrows(IllegalArgumentException.class, () -> Main.validate(matrix));
                // Restore the bit to original
                matrix[y][21 - 7 + x] = !matrix[y][21 - 7 + x];

                // Bottom-left finder
                matrix[21 - 7 + y][x] = !matrix[21 - 7 + y][x];
                assertThrows(IllegalArgumentException.class, () -> Main.validate(matrix));
                // Restore the bit to original
                matrix[21 - 7 + y][x] = !matrix[21 - 7 + y][x];
            }
        }
    }

    private boolean isReserved(int y, int x) {
        return (y < 8 && x < 8) || (y < 8 && x >= (21 - 8)) || (y >= (21 - 8) && x < 8);
    }
}