
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main does not throw any exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRendering() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, ascii.split("\n").length, "Matrix must be 21 lines tall.");
        assertEquals(21, ascii.split("\n")[0].length(), "Each line must be 21 characters wide.");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "DATA";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!isReservedCell(new int[]{i, j})) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix), "Matrix with flipped data bit should be invalid.");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding invalid matrix should throw exception.");
                    // Flip the bit back to original
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the top-left finder pattern
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid.");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding invalid matrix should throw exception.");
                // Flip the bit back to original
                matrix[i][j] = !matrix[i][j];
            }
        }
    }

    private boolean isReservedCell(int[] coordinate) {
        int x = coordinate[0];
        int y = coordinate[1];

        // Top left
        if ((x < 8 && y < 8) || // Finder pattern
            (x == 6 && (y == 6 || y == 8 || y == 9)) || // Quiet zones around finder
            (x == 5 && (y == 6 || y == 9)) ||
            (x == 4 && (y == 6 || y == 9)) ||
            (x == 3 && (y == 6 || y == 9)) ||
            (x == 2 && (y == 6 || y == 9)) ||
            (x == 1 && (y == 6 || y == 9)) ||
            (x == 0 && (y == 6 || y == 9)) ||
            (x == 6 && y == 5) || // Vertical quiet zone
            (x == 6 && y == 4) ||
            (x == 6 && y == 3) ||
            (x == 6 && y == 2) ||
            (x == 6 && y == 1) ||
            (x == 6 && y == 0)) {

            return true;
        }

        // Top right
        if ((x < 8 && y > 13 && y < 21) || // Finder pattern
            ((y == 15 || y == 17 || y == 16) && (x == 6 || x == 5 || x == 4 || x == 3 || x == 2 || x == 1 || x == 0)) || // Quiet zones around finder
            ((y == 15 || y == 16) && (x == 6))) {

            return true;
        }

        // Bottom left
        if ((x > 13 && y < 8) || // Finder pattern
            ((y == 6 || y == 5 || y == 4 || y == 3 || y == 2 || y == 1 || y == 0) && (x == 15 || x == 16 || x == 17 || x == 18 || x == 19)) || // Quiet zones around finder
            ((y == 6) && (x == 16))) {

            return true;
        }

        return false;
    }
}