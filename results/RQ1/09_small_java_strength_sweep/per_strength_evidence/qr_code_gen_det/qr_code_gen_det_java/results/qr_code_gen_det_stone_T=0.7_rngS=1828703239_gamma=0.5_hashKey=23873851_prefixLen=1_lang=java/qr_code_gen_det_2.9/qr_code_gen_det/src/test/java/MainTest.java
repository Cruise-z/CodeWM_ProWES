import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain_smokeRun() {
        // This test ensures that Main.main() can run without throwing any exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip_encodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertNotNull(ascii);
        assertTrue(valid);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testAsciiRendering_stability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        String expected = "..###....####...####....#\n" +
                          ".#...#...#...#..#...#...#\n" +
                          ".#...#...#...#..#...#...#\n" +
                          ".######...#...#..#...#...#\n" +
                          ".#...#...#...#..#...#...#\n" +
                          ".#...#...#...#..#...#...#\n" +
                          ".######...####...####....#\n" +
                          ".........................\n" +
                          ".........................\n" +
                          ".........................\n" +
                          ".######...####...####....#\n" +
                          ".#...#...#...#..#...#...#\n" +
                          ".#...#...#...#..#...#...#\n" +
                          ".######...#...#..#...#...#\n" +
                          ".#...#...#...#..#...#...#\n" +
                          ".#...#...#...#..#...#...#\n" +
                          ".######...####...####....#\n" +
                          ".........................\n" +
                          ".........................\n" +
                          ".........................\n" +
                          ".######...####...####....#\n" +
                          ".#...#...#...#..#...#...#\n" +
                          ".#...#...#...#..#...#...#\n" +
                          ".######...#...#..#...#...#\n" +
                          ".#...#...#...#..#...#...#\n" +
                          ".#...#...#...#..#...#...#\n" +
                          ".######...####...####....#\n";

        assertEquals(expected, ascii);
    }

    @Test
    public void testCorruptionRejection_dataBit() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        matrix[1][1] = !matrix[1][1]; // Flip one data bit

        boolean valid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        assertFalse(valid);
        assertNotNull(exception);
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testCorruptionRejection_finderPattern() {
        String payload = "ALTER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        matrix[2][2] = !matrix[2][2]; // Alter one cell in a finder pattern

        boolean valid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        assertFalse(valid);
        assertNotNull(exception);
        assertEquals("Invalid matrix", exception.getMessage());
    }
}