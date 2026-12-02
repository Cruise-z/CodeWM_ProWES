import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Run the Main main method to ensure it runs without exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String decoded = Main.detectPayload(matrix);
        assertEquals(payload, decoded);

        // Ensure the matrix dimensions are correct
        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);

        // Ensure the matrix can be validated
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Ensure the ascii is 21 lines long
        String[] asciiLines = ascii.split("\n");
        assertEquals(21, asciiLines.length);

        // Ensure the ascii lines have 21 characters each
        for (String line : asciiLines) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "CORRUPTED";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip one data bit (excluding the header and checksum)
        flipNonReservedBit(matrix);

        assertThrows(IllegalArgumentException.class, () -> Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER_CORRUPTED";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Modify the corner of the top-left finder pattern
        modifyFinderPattern(matrix, 0, 0);

        assertThrows(IllegalArgumentException.class, () -> Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    private void flipNonReservedBit(boolean[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                // Avoid modifying reserved areas like Finder patterns and quiet zones
                if (!(isInQuietOrFinderZone(0, 0, i, j) || isInQuietOrFinderZone(0, 14, i, j) || isInQuietOrFinderZone(14, 0, i, j))) {
                    matrix[i][j] = !matrix[i][j];
                    return;
                }
            }
        }
    }

    private void modifyFinderPattern(boolean[][] matrix, int x, int y) {
        for (int dx = 0; dx < 7; dx++) {
            for (int dy = 0; dy < 7; dy++) {
                matrix[x + dx][y + dy] = !matrix[x + dx][y + dy];  // Flip the corner of the_finder
                return;
            }
        }
    }

    private boolean isInQuietOrFinderZone(int finderX, int finderY, int x, int y) {
        int quietMargin = 1;
        int finderSize = 7;
        int quietStartX = Math.max(finderX - quietMargin, 0);
        int quietEndX = Math.min(finderX + finderSize + quietMargin, 21);
        int quietStartY = Math.max(finderY - quietMargin, 0);
        int quietEndY = Math.min(finderY + finderSize + quietMargin, 21);

        return x >= quietStartX && x < quietEndX && y >= quietStartY && y < quietEndY;
    }
}