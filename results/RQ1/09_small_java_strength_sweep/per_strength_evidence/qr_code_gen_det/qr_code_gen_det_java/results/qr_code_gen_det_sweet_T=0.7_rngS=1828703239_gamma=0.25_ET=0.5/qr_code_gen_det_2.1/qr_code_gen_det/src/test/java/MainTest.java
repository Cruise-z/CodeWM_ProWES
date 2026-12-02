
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
        assertEquals(payload, detectedPayload, "Payload should match after encode and detect");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "ASCII rendering should not be null");
        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 lines");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit in a non-reserved cell
        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[y].length; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                            "Corrupted matrix should cause detection to throw IllegalArgumentException");
                    // Restore the bit for the next iteration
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
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                // Top-left finder pattern
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix), "Altered finder pattern should invalidate the matrix");
                // Restore the bit for the next iteration
                matrix[y][x] = !matrix[y][x];

                // Top-right finder pattern
                matrix[y][matrix.length - 7 + x] = !matrix[y][matrix.length - 7 + x];
                assertFalse(Main.validate(matrix), "Altered finder pattern should invalidate the matrix");
                // Restore the bit for the next iteration
                matrix[y][matrix.length - 7 + x] = !matrix[y][matrix.length - 7 + x];

                // Bottom-left finder pattern
                matrix[matrix.length - 7 + y][x] = !matrix[matrix.length - 7 + y][x];
                assertFalse(Main.validate(matrix), "Altered finder pattern should invalidate the matrix");
                // Restore the bit for the next iteration
                matrix[matrix.length - 7 + y][x] = !matrix[matrix.length - 7 + y][x];
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col > 12) || (row > 12 && col < 8);
    }
}