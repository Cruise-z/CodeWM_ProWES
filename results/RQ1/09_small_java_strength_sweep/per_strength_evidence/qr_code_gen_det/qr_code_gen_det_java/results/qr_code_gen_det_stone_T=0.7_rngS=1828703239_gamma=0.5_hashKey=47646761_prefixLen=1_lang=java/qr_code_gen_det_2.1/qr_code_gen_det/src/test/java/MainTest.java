import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Run the main method to ensure it completes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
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
                     "...........................", ascii);
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!(i < 7 && j < 7) && // Top left
                    !(i < 7 && j >= 14) && // Top right
                    !(i >= 14 && j < 7)) { // Bottom left
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Flip the bit back to original
                    matrix[i][j] = !matrix[i][j];
                    break;
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the top-left finder pattern
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Flip the bit back to original
                matrix[i][j] = !matrix[i][j];
            }
        }
    }
}