
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod_smokeRun() {
        // Call the main method and ensure it returns without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload_roundtrip() {
        // Encode a payload and immediately decode it; verify the result matches the original payload
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload must match the original payload after encode and decode cycle.");
    }

    @Test
    public void testRenderAscii_dimensionsAndCharacters() {
        // Encode a payload and render it; verify dimensions and characters
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length, "Rendered ASCII must have exactly 21 lines for a 21x21 matrix.");
        for (String line : lines) {
            assertEquals(21, line.length(), "Each line in rendered ASCII must have exactly 21 characters.");
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Rendered ASCII must only contain '#' for true and '.' for false.");
            }
        }
    }

    @Test
    public void testMatrixValidity_corruptionRejection() {
        // Encode a payload and corrupt a data cell; verify matrix validation fails and detection throws an exception
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a known data cell, assuming we know one exists
        for (int y = 0; y < Main.ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.SIZE; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x]; // Flip the bit
                    // Check that the matrix is no longer valid
                    assertFalse(Main.validate(matrix), "Matrix must be invalid after data corruption.");
                    // Check that decoding throws an exception
                    Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertEquals("Invalid matrix", exception.getMessage(), "Decoding corrupted matrix must throw IllegalArgumentException with correct message.");
                    // Restore the bit and continue checking next bit
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testMatrixValidity_finderPatternCorruptionRejection() {
        // Encode a payload and corrupt a finder pattern cell; verify matrix validation fails and detection throws an exception
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Choose a known finder pattern cell, assuming we know one exists
        for (int y : new int[]{2, 4, 6, 9, 11, 13}) {
            for (int x : new int[]{2, 4, 6, 9, 11, 13}) {
                // Check if we're dealing with one of the outer frames
                if (((y == 2 || y == 4 || y == 6 || y == 9 || y == 11 || y == 13) &&
                     (x == 2 || x == 4 || x == 6 || x == 9 || x == 11 || x == 13)) ||
                    ((y == 9 || y == 11 || y == 13) &&
                     (x == 9 || x == 11 || x == 13))) {
                    // Backup the bit so we can restore afterward
                    boolean bitBackup = matrix[y][x];
                    // Flip the bit in the finder pattern
                    matrix[y][x] = !matrix[y][x];
                    // Check that the matrix is no longer valid
                    assertFalse(Main.validate(matrix), "Matrix must be invalid after finder pattern corruption.");
                    // Check that decoding throws an exception
                    Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertEquals("Invalid matrix", exception.getMessage(), "Decoding corrupted matrix must throw IllegalArgumentException with correct message.");
                    // Restore the bit so we do not interfere with other checks
                    matrix[y][x] = bitBackup;
                }
            }
        }
    }

    // Helper function to check if a cell is reserved by a finder pattern or quiet zone
    private boolean isReservedCell(int row, int col) {
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                // Check top-left, top-right, bottom-left patterns plus bottom-left again
                if (Math.abs(row - y) <= 4 && Math.abs(col - x) <= 4) {
                    return true;
                }
            }
        }
        return false;
    }
}