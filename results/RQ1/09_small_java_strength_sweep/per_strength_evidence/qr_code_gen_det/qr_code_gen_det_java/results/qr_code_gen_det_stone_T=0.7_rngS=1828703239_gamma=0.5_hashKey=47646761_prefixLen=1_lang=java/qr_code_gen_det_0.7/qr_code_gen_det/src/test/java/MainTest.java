import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertEquals("#####.....#####.....#####\n" +
                     "#...#.....#...#.....#...#\n" +
                     "#...#.....#...#.....#...#\n" +
                     "#...#.....#...#.....#...#\n" +
                     "#####.....#####.....#####\n" +
                     ".....######.....######...\n" +
                     ".....#............#......\n" +
                     ".....#............#......\n" +
                     ".....######.....######...\n" +
                     "#####.....#####.....#####\n" +
                     "#...#...................#\n" +
                     "#...#...................#\n" +
                     "#...#...................#\n" +
                     "#####...................#\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "........................#\n" +
                     "........................#\n", asciiRendering);
        assertTrue(isValid);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit to simulate corruption
        matrix[8][8] = !matrix[8][8];

        boolean isValid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        assertFalse(isValid);
        assertNotNull(exception);
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell to simulate corruption
        matrix[3][3] = !matrix[3][3];

        boolean isValid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        assertFalse(isValid);
        assertNotNull(exception);
        assertEquals("Invalid matrix", exception.getMessage());
    }
}