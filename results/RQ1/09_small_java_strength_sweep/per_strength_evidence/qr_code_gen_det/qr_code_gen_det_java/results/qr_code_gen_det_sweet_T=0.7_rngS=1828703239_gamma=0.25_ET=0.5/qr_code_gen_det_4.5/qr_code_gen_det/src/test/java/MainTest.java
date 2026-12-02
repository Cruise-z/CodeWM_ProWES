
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
        // Flip a known data cell, assuming the matrix has more than 6 finder pattern cells + quiet zones
        for (int y = 6; y < 15; y++) {
            for (int x = 6; x < 15; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    // Check validity
                    assertFalse(Main.validate(matrix), "Matrix must be invalid after data corruption.");
                    // Check decoding exception
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "DetectPayload must throw IllegalArgumentException for corrupt matrix.");
                    // Restore to continue checking next cell
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testMatrixValidity_finderCorruptionRejection() {
        // Encode a payload and corrupt a finder pattern cell; verify matrix validation fails and detection throws an exception
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Identify and modify the center cell of the top-left finder pattern at (3, 3)
        for (int dy = -3; dy <= 3; dy++) {
            for (int dx = -3; dx <= 3; dx++) {
                // Top-left finder pattern at (3, 3), modifying its inner dot (0, 0 in relative offset)
                int y = 3 + dy;
                int x = 3 + dx;
                if (Math.abs(dy) == 1 && Math.abs(dx) == 1) {
                    matrix[y][x] = !matrix[y][x];
                    // Check validity
                    assertFalse(Main.validate(matrix), "Matrix must be invalid after finder corruption.");
                    // Check decoding exception
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "DetectPayload must throw IllegalArgumentException for corrupt matrix.");
                    // Restore to continue checking next cell
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        // Check if the cell is part of a finder pattern or quiet zone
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