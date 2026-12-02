import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main does not throw any exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayloadRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testRenderAsciiStability() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        String asciiRepresentation = Main.renderAscii(matrix);
        assertEquals(21, asciiRepresentation.split("\n").length);
        for (String line : asciiRepresentation.split("\n")) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testValidateWithCorruptedDataBit() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        // Corrupt a non-reserved data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Revert the change for next iteration
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testValidateWithCorruptedFinderPattern() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        // Corrupt a cell in the top-left finder pattern
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Revert the change for next iteration
                matrix[i][j] = !matrix[i][j];
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        int[][] centers = {{3, 3}, {3, 17}, {17, 3}};
        for (int[] center : centers) {
            int cx = center[0];
            int cy = center[1];
            for (int i = cx - 4; i <= cx + 4; i++) {
                for (int j = cy - 4; j <= cy + 4; j++) {
                    if (Math.abs(i - cx) <= 3 || Math.abs(j - cy) <= 3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}