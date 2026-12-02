
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod() {
        // Call the main method and ensure it returns without exceptions
        Main.main(new String[]{"test"});
        // No assertions needed here, we just need to ensure that the main method does not throw
    }

    @Test
    public void testEncodeToMatrixAndDetectPayloadRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload must match the original payload after encode and decode cycle.");
    }

    @Test
    public void testMatrixRenderingStability() {
        String payload = "EXAMPLE";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII must not be null.");

        // Check dimensions
        String[] lines = ascii.split("\n");
        assertEquals(ModuleMatrix.SIZE, lines.length, "Rendered ASCII must have exactly 21 lines for a 21x21 matrix.");

        for (String line : lines) {
            assertEquals(ModuleMatrix.SIZE, line.length(), "Each line in rendered ASCII must have exactly 21 characters.");
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Rendered ASCII must contain only '#' or '.' characters.");
            }
        }
    }

    @Test
    public void testMatrixData CorruptionRejection() {
        String payload = "CHECK";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one non-reserved data bit
        for (int y = 0; y < ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < ModuleMatrix.SIZE; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    // Check that the matrix is no longer valid after corruption
                    assertFalse(Main.validate(matrix), "Matrix must be invalidated after data corruption.");
                    // Check that detectPayload throws an exception after corruption
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "DetectPayload must throw IllegalArgumentException for corrupt matrix.");
                    // Restore the bit for next iteration
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testMatrixFinder CorruptionRejection() {
        String payload = "VERIFY";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Identify the center cell of the top-left finder pattern and corrupt it
        for (int y = 4; y <= 6; y++) {
            for (int x = 4; x <= 6; x++) {
                // Backup the state before corrupting
                boolean originalState = matrix[y][x];
                // Flip the bit in the center cell
                matrix[y][x] = !matrix[y][x];

                // Check that the matrix is no longer valid after corruption
                assertFalse(Main.validate(matrix), "Matrix must be invalidated after finder pattern corruption.");
                // Check that detectPayload throws an exception after corruption
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "DetectPayload must throw IllegalArgumentException for corrupt matrix.");

                // Restore the bit in the center cell
                matrix[y][x] = originalState;
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        // Check if the cell is part of finder pattern or quiet zone
        return (row < 9 && col < 9) ||
               (row < 9 && col > 11) ||
               (row > 11 && col < 9);
    }
}