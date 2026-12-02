import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with no arguments; ensure it runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testRenderAsciiStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String expectedAscii = 
            "###################.............\n" +
            "#...#...#...#...#.............\n" +
            "#...#.............#.............\n" +
            "#...#.............#.............\n" +
            "#...#...#...#...#.............\n" +
            "..............................\n" +
            "..............................\n" +
            "..............................\n" +
            "..............................\n" +
            "..............................\n" +
            "..............................\n" +
            "..............................\n" +
            "..............................\n" +
            "..............................\n" +
            "..............................\n" +
            "..............................\n" +
            "..............................\n" +
            "..............................\n" +
            "..............................\n" +
            "..............................\n" +
            "..............................\n";
        assertEquals(expectedAscii, ascii);
    }

    @Test
    public void testValidateWithCorruptedDataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a data cell (e.g., at position (5, 5))
        matrix[5][5] = !matrix[5][5];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testValidateWithCorruptedFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell (e.g., at position (0, 0))
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}