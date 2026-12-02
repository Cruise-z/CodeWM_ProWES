
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload must match the original payload after encode and detect");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII must not be null");
        assertFalse(ascii.isEmpty(), "Rendered ASCII must not be empty");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII must have 21 lines for a 21x21 matrix");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit to introduce corruption
        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[y].length; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    // Check that the matrix is no longer valid after corruption
                    assertFalse(Main.validate(matrix), "Matrix must be invalid after data corruption");
                    // Check that detectPayload throws an exception after corruption
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit to its original state
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one of the finder patterns
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                // Modify a cell within the finder pattern
                matrix[y][x] = !matrix[y][x];
                // Check that the matrix is no longer valid after corruption
                assertFalse(Main.validate(matrix), "Matrix must be invalid after finder corruption");
                // Check that detectPayload throws an exception after corruption
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit to its original state
                matrix[y][x] = !matrix[y][x];
            }
        }

        // Check bottom-left finder pattern
        matrix[14][0] = !matrix[14][0];
        assertFalse(Main.validate(matrix), "Matrix must be invalid after bottom-left finder corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        matrix[14][0] = !matrix[14][0];
    }

    private boolean isReservedCell(int row, int col) {
        // Check if the cell is within the area reserved for finder patterns and quiet zones
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                if (Math.abs(row - y) <= 4 && Math.abs(col - x) <= 4) {
                    return true;
                }
            }
        }
        return Math.abs(row - 14) <= 4 && col == 0; // Bottom-left finder pattern
    }
}