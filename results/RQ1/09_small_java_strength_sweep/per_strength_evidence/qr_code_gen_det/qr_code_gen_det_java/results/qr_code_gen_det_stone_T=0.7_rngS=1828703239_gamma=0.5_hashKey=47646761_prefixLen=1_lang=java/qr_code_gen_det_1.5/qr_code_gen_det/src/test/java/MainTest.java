import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main to ensure it runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);

        String ascii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));

        // Assert ASCII rendering stability
        assertEquals("#######.....#####..........\n" +
                     "#....#....#.......#......#\n" +
                     "#....#....#.......#......#\n" +
                     "#....#....#.......#......#\n" +
                     "#######.....#####..........\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................", ascii);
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
                    // Revert the change to check next bit
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Revert the change to check next cell
                matrix[i][j] = !matrix[i][j];
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col >= 14) || (row >= 14 && col < 8);
    }
}