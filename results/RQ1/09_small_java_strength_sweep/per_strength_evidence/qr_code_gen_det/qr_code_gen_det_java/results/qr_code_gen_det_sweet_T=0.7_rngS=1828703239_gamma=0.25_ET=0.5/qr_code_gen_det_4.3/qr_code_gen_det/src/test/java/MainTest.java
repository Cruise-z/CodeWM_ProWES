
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
        for (int y : new int[]{2, 4, 6, 8, 12, 14, 16, 18, 20}) {
            for (int x : new int[]{2, 4, 6, 8, 12, 14, 16, 18, 20}) {
                // Check if the cell is part of a finder pattern and modify it
                if (isFinderPatternCell(y, x)) {
                    matrix[y][x] = !matrix[y][x]; // Flip the bit
                    // Check that the matrix is no longer valid
                    assertFalse(Main.validate(matrix), "Matrix must be invalid after finder pattern corruption.");
                    // Check that decoding throws an exception
                    Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertEquals("Invalid matrix", exception.getMessage(), "Decoding corrupted matrix must throw IllegalArgumentException with correct message.");
                    // Restore the bit and continue checking next bit
                    matrix[y][x] = !matrix[y][x];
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

    // Helper function to check if a cell is part of a finder pattern
    private boolean isFinderPatternCell(int row, int col) {
        for (int y : new int[]{3, 4, 5, 6, 7, 8, 9}) {
            for (int x : new int[]{3, 4, 5, 6, 7, 8, 9}) {
                // Check top-left, top-right, bottom-left patterns plus bottom-left again
                if (((row == 0 || row == 14) && col == y) || ((col == 0 || col == 14) && row == y) || (row == 14 && col == y && col == 3)) {
                    return true;
                }
            }
        }
        return false;
    }
}