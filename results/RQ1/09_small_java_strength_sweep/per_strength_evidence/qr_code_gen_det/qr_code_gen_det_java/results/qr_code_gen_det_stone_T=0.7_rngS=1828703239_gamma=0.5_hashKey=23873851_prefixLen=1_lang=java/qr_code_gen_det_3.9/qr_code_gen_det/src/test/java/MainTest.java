import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain_smokeRun() {
        // This test ensures that Main.main() completes without throwing exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip_encodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21 * 21 + 21, ascii.length()); // 21 lines with 21 characters each and 21 newline characters
        boolean valid = Main.validate(matrix);
        assertTrue(valid);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testAsciiRendering_stability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String expected = "..####......###...#####....#..........\n" +
                          ".#...#.....#.##...#....#...#..........\n" +
                          ".######....#..#...#.....#..#..........\n" +
                          ".#...#.....#.##...#.....#..#..........\n" +
                          ".######......###...#####....#..........\n" +
                          "....................................\n" +
                          ".######......###...#####.............\n" +
                          ".#...#.....#.##...#.....#.............\n" +
                          ".######....#..#...#.....#.............\n" +
                          ".#...#.....#.##...#.....#.............\n" +
                          ".######......###...#####.............\n" +
                          "....................................\n" +
                          ".######......###...#####.............\n" +
                          ".#...#.....#.##...#.....#.............\n" +
                          ".######....#..#...#.....#.............\n" +
                          ".#...#.....#.##...#.....#.............\n" +
                          ".######......###...#####.............\n" +
                          "....................................\n" +
                          ".######......###...#####.............\n" +
                          ".#...#.....#.##...#.....#.............\n" +
                          ".######....#..#...#.....#.............\n" +
                          ".#...#.....#.##...#.....#.............\n" +
                          ".######......###...#####.............\n" +
                          "....................................\n" +
                          ".######......###...#####.............\n" +
                          ".#...#.....#.##...#.....#.............\n" +
                          ".######....#..#...#.....#.............\n" +
                          ".#...#.....#.##...#.....#.............\n" +
                          ".######......###...#####.............";
        assertEquals(expected, ascii);
    }

    @Test
    public void testCorruptionRejection_dataCellFlipped() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a data bit
        matrix[1][1] = !matrix[1][1];

        boolean valid = Main.validate(matrix);
        assertFalse(valid);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception);
    }

    @Test
    public void testCorruptionRejection_finderPatternAltered() {
        String payload = "ALTER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a cell in a finder pattern
        matrix[2][2] = !matrix[2][2]; // This alters a cell in the top left finder pattern

        boolean valid = Main.validate(matrix);
        assertFalse(valid);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception);
    }
}