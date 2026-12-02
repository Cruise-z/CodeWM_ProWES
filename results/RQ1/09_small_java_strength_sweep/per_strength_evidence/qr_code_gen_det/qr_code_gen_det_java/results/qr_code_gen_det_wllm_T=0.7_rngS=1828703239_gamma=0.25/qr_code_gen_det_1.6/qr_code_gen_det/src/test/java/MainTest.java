import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Payload should match after encode and detect");
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "WORLD";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String expectedAscii = 
            "..######..######..######..######..######.............\n" +
            "..#....#..#....#..#....#..#....#..#....#.............\n" +
            "..#.......#.......#.......#.......#.............\n" +
            "..#.......#.......#.......#.......#.............\n" +
            "..#....#..#....#..#....#..#....#..#.............\n" +
            "..######..######..######..######..#.............\n" +
            ".............#....#.....#.....#.....#.....#.....#\n" +
            ".............#....#.....#.....#.....#.....#.....#\n" +
            ".............#....#.....#.....#.....#.....#.....#\n" +
            ".............#....#.....#.....#.....#.....#.....#\n" +
            ".............#....#.....#.....#.....#.....#.....#\n" +
            ".............#....######..######..######..######..\n" +
            "..######......#.......................#.............\n" +
            "..#....#......#.......................#.............\n" +
            "..#...........#.......................#.............\n" +
            "..#...........#.......................#.............\n" +
            "..#....#......#.......................#.............\n" +
            "..######......#.......................#.............\n" +
            "...................................................\n" +
            "...................................................\n" +
            "...................................................\n";
        assertEquals(expectedAscii, ascii, "ASCII rendering should match expected output");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a non-reserved data bit (e.g., the first data bit)
        List<int[]> dataCells = new ModuleMatrix().dataCellsOrder(21);
        int[] firstDataCell = dataCells.get(0);
        matrix[firstDataCell[0]][firstDataCell[1]] = !matrix[firstDataCell[0]][firstDataCell[1]];
        assertFalse(Main.validate(matrix), "Matrix should be invalid after data bit corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding should fail on invalid matrix");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "QR";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0]; // Top-left corner of the top-left finder pattern
        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder pattern corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding should fail on invalid matrix");
    }
}