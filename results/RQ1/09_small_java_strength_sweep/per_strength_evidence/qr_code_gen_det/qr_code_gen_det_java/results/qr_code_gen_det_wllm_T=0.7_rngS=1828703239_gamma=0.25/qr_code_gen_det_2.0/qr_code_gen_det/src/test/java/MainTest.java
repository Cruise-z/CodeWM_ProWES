
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and ensure it returns without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding and decoding");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Check the size of the ASCII representation
        String[] lines = ascii.split("\n");
        assertEquals(ModuleMatrix.SIZE, lines.length, "ASCII representation should have 21 lines");

        for (String line : lines) {
            assertEquals(ModuleMatrix.SIZE, line.length(), "Each line should have 21 characters");
        }

        // Check that the ASCII representation only contains '#' and '.'
        for (char c : ascii.toCharArray()) {
            assertTrue(c == '#' || c == '.' || c == '\n', "ASCII representation should only contain '#' and '.'");
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        for (int y = 0; y < ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < ModuleMatrix.SIZE; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix), "Matrix should be invalid after data corruption");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw IllegalArgumentException for corrupted matrix");
                    // Restore the bit to continue checking other bits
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
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                alterFinderCell(matrix, y, x);
                assertFalse(Main.validate(matrix), "Matrix should be invalid after finder corruption");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw IllegalArgumentException for corrupted matrix");
                // Restore the finder pattern to continue checking other finders
                restoreFinderPattern(matrix, y, x);
            }
        }
        alterFinderCell(matrix, 14, 0);
        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw IllegalArgumentException for corrupted matrix");
    }

    private boolean isReservedCell(int y, int x) {
        for (int dy = -1; dy <= 7; dy++) {
            for (int dx = -1; dx <= 7; dx++) {
                if (y + dy == 0 || y + dy == 14) {
                    if (x + dx == 0 || x + dx == 14) {
                        return true;
                    }
                }
                if (y + dy == 14 && x + dx == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    private void alterFinderCell(boolean[][] matrix, int row, int col) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                matrix[row + y][col + x] = !matrix[row + y][col + x];
            }
        }
    }

    private void restoreFinderPattern(boolean[][] matrix, int row, int col) {
        Main.FinderPattern fp = new Main.FinderPattern();
        fp.apply(matrix, row, col);
    }
}