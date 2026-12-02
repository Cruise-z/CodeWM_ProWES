import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with no arguments; ensure it runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testRenderAsciiStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        assertNotNull(asciiRendering);
        assertEquals(21, asciiRendering.split("\n").length);
        assertTrue(asciiRendering.contains("#"));
        assertTrue(asciiRendering.contains("."));
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit to simulate corruption
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!isReserved(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Revert the bit change to test other bits
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        // Revert the change and alter a cell in the top-right finder pattern
        matrix[0][0] = !matrix[0][0];
        matrix[0][14] = !matrix[0][14];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        // Revert the change and alter a cell in the bottom-left finder pattern
        matrix[0][14] = !matrix[0][14];
        matrix[14][0] = !matrix[14][0];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    private boolean isReserved(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col > 12) || (row > 12 && col < 8);
    }
}