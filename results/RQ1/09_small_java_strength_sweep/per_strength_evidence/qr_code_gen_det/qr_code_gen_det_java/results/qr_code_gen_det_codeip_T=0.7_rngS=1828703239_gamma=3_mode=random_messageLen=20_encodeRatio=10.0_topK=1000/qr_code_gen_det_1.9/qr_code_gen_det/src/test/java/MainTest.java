import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main completes without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() throws Exception {
        // Test roundtrip encoding and decoding of a payload.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);

        // Validate the matrix to ensure it's correct.
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testAsciiRenderingStability() throws Exception {
        // Test that ASCII rendering is stable and matches the expected output.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals("#..............#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#..............#\n" +
                     "#.....#####....#\n" +
                     "#.....#####....#\n" +
                     "#.....#####....#\n" +
                     "#.....#####....#\n" +
                     "#.....#####....#\n" +
                     "#.....#####....#\n" +
                     "#..............#\n" +
                     "######.....#####\n" +
                     "######.....#####\n" +
                     "######.....#####\n" +
                     "#..............#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#..............#", asciiRendering);
    }

    @Test
    public void testDataCorruptionRejection() throws Exception {
        // Test that data corruption is detected and rejected.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[y].length; x++) {
                if (!ModuleMatrix.isReserved(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        // Validate should now fail
        assertFalse(Main.validate(matrix));

        // Detection should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    public void testFinderCorruptionRejection() throws Exception {
        // Test that finder pattern corruption is detected and rejected.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                matrix[y][x] = !matrix[y][x];
                break;
            }
        }

        // Validate should now fail
        assertFalse(Main.validate(matrix));

        // Detection should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    // Helper method to simulate flipping a bit in the matrix for testing
    private static void flipBit(boolean[][] matrix) {
        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[y].length; x++) {
                if (!ModuleMatrix.isReserved(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    return;
                }
            }
        }
    }

    // Helper method to simulate altering a finder pattern cell in the matrix for testing
    private static void alterFinderPattern(boolean[][] matrix) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                matrix[y][x] = !matrix[y][x];
                return;
            }
        }
    }
}