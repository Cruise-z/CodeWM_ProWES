import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main completes without exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals("#######.....#####..........\n" +
                     "#....#....#.......#......#\n" +
                     "#####.....#.......#......#\n" +
                     "#........#.......#......#\n" +
                     "#........#####..........\n" +
                     "#........#................\n" +
                     "#........#................\n" +
                     "#........#................\n" +
                     "..........................\n" +
                     "..........................\n" +
                     "..........................\n" +
                     "..........................\n" +
                     "..........................\n" +
                     "..........................\n" +
                     "..........................\n" +
                     "..........................\n" +
                     "..........................\n" +
                     "..........................\n" +
                     "..........................\n" +
                     "..........................", ascii);
        assertTrue(isValid);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Revert the flip for next iteration
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        for (int i = -3; i <= 3; i++) {
            for (int j = -3; j <= 3; j++) {
                int x = 0 + i;
                int y = 0 + j;
                if (x >= 0 && x < matrix.length && y >= 0 && y < matrix[x].length) {
                    matrix[x][y] = !matrix[x][y];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Revert the alteration for next iteration
                    matrix[x][y] = !matrix[x][y];
                }
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 9 && col < 9) || (row < 9 && col > 11) || (row > 11 && col < 9);
    }
}