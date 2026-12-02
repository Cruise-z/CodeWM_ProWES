import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with an empty array to ensure it runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayloadRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixture, detectedPayload, "Encoded and detected payloads should match");
    }

    @Test
    public void testRenderAsciiStability() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String ascii = Main.renderAscii(matrix);
        assertEquals("#######.....#####..........\n" +
                     "#....#....#.......#......#\n" +
                     "######....#.......#......#\n" +
                     "#........#.......#......#\n" +
                     "#........#####..........\n" +
                     "#........................\n" +
                     "#........................\n" +
                     "#...........#...........\n" +
                     "#...........#...........\n" +
                     "#...........#...........\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "#####.........#.........#\n" +
                     "#....#.......#.......#.#\n" +
                     "######.......#.......###\n" +
                     "#............#.........#\n" +
                     "#............#.........#\n" +
                     "........................#\n" +
                     "........................#", ascii, "ASCII rendering should be stable and match expected output");
    }

    @Test
    public void testCorruptionRejectionByFlippingDataBit() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        // Flip a non-reserved data bit
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!(i < 7 && j < 7) &&  // Top-left finder
                    !(i < 7 && j >= 14) && // Top-right finder
                    !(i >= 14 && j < 7)) {  // Bottom-left finder
                    matrix[i][j] = !matrix[i][j];
                    break;
                }
            }
        }
        assertFalse(Main.validate(matrix), "Matrix with flipped data bit should be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detecting payload from invalid matrix should throw IllegalArgumentException");
    }

    @Test
    public void testFinderCorruptionRejectionByModifyingFinderPattern() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        // Modify the top-left finder pattern
        matrix[0][0] = false;
        assertFalse(Main.validate(matrix), "Matrix with modified finder pattern should be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detecting payload from invalid matrix should throw IllegalArgumentException");
    }
}