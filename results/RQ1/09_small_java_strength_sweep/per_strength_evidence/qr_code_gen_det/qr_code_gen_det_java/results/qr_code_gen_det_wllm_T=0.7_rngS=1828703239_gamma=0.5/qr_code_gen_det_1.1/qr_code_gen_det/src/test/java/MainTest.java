import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method to ensure it runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload, "Detected payload does not match original");
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Expected ASCII representation
        String expectedAscii = "..###....####...####...####...####...####...####...####...####...####...####...####...####...####...####...####...####...####...####...\n" +
                             ".#...#...#...#..#.......#.......#.......#.......#.......#.......#.......#.......#.......#.......#.......#.......#\n" +
                             ".#...#...#...#..#.......#.......#.......#.......#.......#.......#.......#.......#.......#.......#.......#.......#\n" +
                             "######...####...####...####...####...####...####...####...####...####...####...####...####...####...####...####...####...\n" +
                             ".#...#...#.......#.......#.......#.......#.......#.......#.......#.......#.......#.......#.......#.......#.......#\n" +
                             ".#...#...#.......#.......#.......#.......#.......#.......#.......#.......#.......#.......#.......#.......#.......#\n" +
                             "..###....#####...#####...#####...#####...#####...#####...#####...#####...#####...#####...#####...#####...#####...#####...#####...\n" +
                             "..............................................................####...####...####...####...####...####...####...####...####...\n" +
                             "..............................................................#...#..#.......#.......#.......#.......#.......#.......#\n" +
                             "..............................................................#...#..#.......#.......#.......#.......#.......#.......#\n" +
                             "..............................................................######...####...####...####...####...####...####...####...####...\n" +
                             "..............................................................#.......#.......#.......#.......#.......#.......#.......#\n" +
                             "..............................................................#.......#.......#.......#.......#.......#.......#.......#\n" +
                             ".......................................................................................####...####...####...####...\n" +
                             ".......................................................................................#.......#.......#.......#\n" +
                             ".......................................................................................#.......#.......#.......#\n" +
                             ".......................................................................................######...####...####...####...\n" +
                             ".......................................................................................#.......#.......#.......#\n" +
                             ".......................................................................................#.......#.......#.......#\n" +
                             ".......................................................................................#####...####...####...####...\n";

        assertEquals(expectedAscii, ascii, "ASCII rendering does not match expected output");
    }

    @Test
    public void testValidateWithCorruptedDataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        matrix[5][5] = !matrix[5][5];

        assertFalse(Main.validate(matrix), "Matrix validation should fail with corrupted data cell");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        assertEquals("Invalid matrix", exception.getMessage(), "Detect payload should throw IllegalArgumentException for invalid matrix");
    }

    @Test
    public void testValidateWithCorruptedFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix validation should fail with corrupted finder pattern");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        assertEquals("Invalid matrix", exception.getMessage(), "Detect payload should throw IllegalArgumentException for invalid matrix");
    }
}