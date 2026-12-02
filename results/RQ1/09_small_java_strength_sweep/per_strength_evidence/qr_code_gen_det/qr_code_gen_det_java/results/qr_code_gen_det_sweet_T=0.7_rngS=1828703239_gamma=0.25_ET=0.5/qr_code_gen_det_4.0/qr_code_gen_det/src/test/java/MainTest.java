
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod_smokeTest() {
        // Call the main method and ensure it returns without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload_roundtripTest() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload must match the original payload after encode and decode.");

        // Also check the matrix validation
        assertTrue(Main.validate(matrix), "Matrix must be valid after encoding.");
    }

    @Test
    public void testMatrixRendering_asciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Check dimensions
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length, "Matrix must render exactly 21 lines for 21x21 grid.");

        for (String line : lines) {
            assertEquals(21, line.length(), "Each line must render exactly 21 characters.");
        }

        // Check that the matrix only contains the expected characters
        for (char c : ascii.toCharArray()) {
            assertTrue(c == '#' || c == '.' || c == '\n', "Matrix must render only '#' (black), '.' (white), and newline characters.");
        }
    }

    @Test
    public void testMatrixWithOneDataBitFlipped_corruptionRejectionTest() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one non-reserved data bit in the matrix
        for (int y = 0; y < Main.ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.SIZE; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    // Check that the matrix is no longer valid after corruption
                    assertFalse(Main.validate(matrix), "Matrix must be invalid after data bit modification.");
                    // Check that the corruption throws an exception on payload detection
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit to its original state before continuing the test
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testMatrixWithOneFinderPatternCellCorrupted_finderCorruptionRejectionTest() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one cell in a finder pattern at (0,0)
        for (int y = 0; y < Main.FinderPattern.FINDER_SIZE; y++) {
            for (int x = 0; x < Main.FinderPattern.FINDER_SIZE; x++) {
                // Check that the matrix is valid before modification
                assertTrue(Main.validate(matrix), "Matrix must be valid before finder pattern corruption.");
                // Flip the bit in the finder pattern
                matrix[y][x] = !matrix[y][x];
                // Check that the matrix is no longer valid after corruption
                assertFalse(Main.validate(matrix), "Matrix must be invalid after finder pattern corruption.");
                // Check that the corruption throws an exception on payload detection
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit to its original state before continuing the test
                matrix[y][x] = !matrix[y][x];
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        // Check if the cell is part of a finder pattern or quiet zone
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                // Check top-left, top-right, bottom-left patterns plus quiet zones
                if (Math.abs(row - y) <= 8 && Math.abs(col - x) <= 8) {
                    return true;
                }
            }
        }
        // Check bottom-left pattern and quiet zone
        return Math.abs(row - 14) <= 8 && col <= 8;
    }
}