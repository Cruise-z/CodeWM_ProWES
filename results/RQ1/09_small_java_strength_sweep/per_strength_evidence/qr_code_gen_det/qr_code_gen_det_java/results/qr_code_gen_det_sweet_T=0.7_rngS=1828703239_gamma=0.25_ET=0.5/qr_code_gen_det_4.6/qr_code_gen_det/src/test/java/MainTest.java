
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
    public void testRenderAscii_matrixRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRepresentation = Main.renderAscii(matrix);
        
        // Check dimensions
        String[] lines = asciiRepresentation.split("\n");
        assertEquals(21, lines.length, "Matrix must render with 21 lines for a 21x21 matrix.");
        for (String line : lines) {
            assertEquals(21, line.length(), "Each line must render with 21 characters.");
        }
        
        // Check that the result only contains '#' and '.' characters
        for (char c : asciiRepresentation.toCharArray()) {
            assertTrue(c == '#' || c == '.' || c == '\n', "Matrix must render only with '#' and '.' characters, except newline.");
        }
    }

    @Test
    public void testValidate_dataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one non-reserved data bit in the matrix
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    // Check that the matrix is no longer valid after corruption
                    assertFalse(Main.validate(matrix), "Matrix must be invalid after data cell corruption.");
                    // Restore the bit to proceed with other checks
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testValidate_finderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Check each finder pattern and corrupt a known black pixel
        for (int y : new int[]{1, 4, 15}) {
            for (int x : new int[]{1, 4, 15}) {
                // Check that the matrix has the expected finder pattern initially
                assertTrue(isValidFinderPatternAt(matrix, y, x), "Finder pattern at (" + y + ", " + x + ") must be valid initially.");
                
                // Corrupt one known black pixel in the outer frame of the finder pattern
                matrix[y][x] = false;
                
                // Check that the matrix is no longer valid after corruption
                assertFalse(Main.validate(matrix), "Matrix must be invalid after finder pattern corruption.");
                
                // Restore the bit to proceed with other checks
                matrix[y][x] = true;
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

    private boolean isValidFinderPatternAt(boolean[][] m, int y, int x) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, y, x);
    }
}