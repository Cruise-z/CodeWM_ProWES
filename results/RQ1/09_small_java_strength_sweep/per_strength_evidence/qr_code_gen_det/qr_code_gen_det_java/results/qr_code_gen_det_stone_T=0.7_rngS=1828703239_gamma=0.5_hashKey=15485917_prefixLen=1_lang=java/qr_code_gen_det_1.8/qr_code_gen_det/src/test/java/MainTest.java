import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without exceptions
        Main.main(new String[]{});
        assertTrue(true);  // If main completes successfully, this assertion will pass
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "WORLD";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        assertNotNull(asciiRender);
        assertEquals(21, asciiRender.split("\n").length);
        for (String line : asciiRender.split("\n")) {
            assertEquals(21, line.length());
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.');
            }
        }
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip a non-reserved data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!ModuleMatrix.isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Revert the change for the next iteration
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "QR";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Alter a finder pattern cell
        FinderPattern fp = new FinderPattern();
        int[] finderPositions = {0, 14};
        for (int pos : finderPositions) {
            for (int i = 0; i < FinderPattern.SIZE; i++) {
                for (int j = 0; j < FinderPattern.SIZE; j++) {
                    if (!fp.validate(matrix, pos, pos) ||
                        !fp.validate(matrix, pos, 14 - pos) ||
                        !fp.validate(matrix, 14 - pos, pos)) {
                        matrix[pos + i][pos + j] = !matrix[pos + i][pos + j];
                        assertFalse(Main.validate(matrix));
                        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                        // Revert the change for the next iteration
                        matrix[pos + i][pos + j] = !matrix[pos + i][pos + j];
                    }
                }
            }
        }
    }
}