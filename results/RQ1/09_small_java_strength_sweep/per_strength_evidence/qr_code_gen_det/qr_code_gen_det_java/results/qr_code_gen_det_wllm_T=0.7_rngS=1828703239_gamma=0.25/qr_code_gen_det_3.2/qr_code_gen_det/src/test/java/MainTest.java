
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
        assertEquals(payload, detectedPayload, "Detected payload does not match original payload after encode and detect");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII representation should not be null");
        assertFalse(ascii.isEmpty(), "Rendered ASCII representation should not be empty");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII representation should have exactly 21 lines for a 21x21 matrix");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one data bit in the matrix
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                // Skip reserved cells
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    // Check that the matrix is no longer valid after corruption
                    assertFalse(Main.validate(matrix), "Matrix validation should fail after data bit corruption");
                    // Check that detectPayload throws an exception after corruption
                    Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertNotNull(exception.getMessage(), "Exception message should not be null for corrupted matrix");
                    // Restore the bit to its original state before continuing
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one cell in a finder pattern
        for (int y : new int[]{0, 0, 14}) {
            for (int x : new int[]{0, 14, 0}) {
                // Iterate through each cell in the finder pattern's template
                for (int dy = -1; dy <= 7; dy++) {
                    for (int dx = -1; dx <= 7; dx++) {
                        int actualY = y + dy;
                        int actualX = x + dx;
                        // Check if the cell is within the matrix bounds and not the center quiet zone cell
                        if (actualY >= 0 && actualY < 21 && actualX >= 0 && actualX < 21 && !(y == actualY && x + 3 == actualX && dy == 3 && dx == 3)) {
                            // Temporarily invert the bit in this position
                            matrix[actualY][actualX] = !matrix[actualY][actualX];
                            // Check that the matrix is no longer valid after corruption
                            assertFalse(Main.validate(matrix), "Matrix validation should fail after finder pattern corruption");
                            // Check that detectPayload throws an exception after corruption
                            Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                            assertNotNull(exception.getMessage(), "Exception message should not be null for corrupted matrix");
                            // Restore the bit to its original state before continuing
                            matrix[actualY][actualX] = !matrix[actualY][actualX];
                        }
                    }
                }
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        return (Math.abs(row - 7) < 4 && Math.abs(col - 7) < 4) ||
               (Math.abs(row - 7) < 4 && col == 0) ||
               (Math.abs(row - 7) < 4 && col == 20) ||
               (Math.abs(col - 7) < 4 && row == 0) ||
               (Math.abs(col - 7) < 4 && row == 20);
    }
}