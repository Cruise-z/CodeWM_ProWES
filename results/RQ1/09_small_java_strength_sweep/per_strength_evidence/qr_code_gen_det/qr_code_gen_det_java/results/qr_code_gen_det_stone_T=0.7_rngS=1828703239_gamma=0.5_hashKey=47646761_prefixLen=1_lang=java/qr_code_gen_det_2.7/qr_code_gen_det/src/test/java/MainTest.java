import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Run the main method to ensure it completes without exceptions
        Main.main(new String[]{});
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
                     "..........................\n", ascii);
        assertTrue(isValid);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!(i < 7 && j < 7) && !(i < 7 && j >= 14) && !(i >= 14 && j < 7)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Flip the bit back to original
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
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