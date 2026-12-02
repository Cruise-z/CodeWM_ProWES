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
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        assertTrue(valid, "Matrix should be valid after encoding.");
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload.");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        String expectedAscii = "..###...#####...#####...#####...\n" +
                             ".#...#..#.....#.##...#..#.....#..\n" +
                             ".#...#..#.....#.##...#..#.....#..\n" +
                             ".#...#..######.#.##...#..######..\n" +
                             "..###...#.....#..####...#.....#..\n" +
                             ".......#.....#..#.......#.....#..\n" +
                             ".......######...#.......######...\n" +
                             ".................##................\n" +
                             ".................##................\n" +
                             ".................##................\n" +
                             ".......######...#.......######...\n" +
                             ".......#.....#..#.......#.....#..\n" +
                             ".......#.....#..#.......#.....#..\n" +
                             ".......######...######..######...\n" +
                             ".................................\n" +
                             ".................................\n" +
                             ".................................\n" +
                             ".................................\n" +
                             ".................................\n" +
                             ".................................\n" +
                             ".................................\n";

        assertEquals(expectedAscii, ascii, "ASCII rendering should match expected output.");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String originalPayload = Main.detectPayload(matrix);

        // Flip a data bit
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after data bit corruption.");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should indicate invalid matrix.");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String originalPayload = Main.detectPayload(matrix);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder pattern corruption.");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should indicate invalid matrix.");
    }
}