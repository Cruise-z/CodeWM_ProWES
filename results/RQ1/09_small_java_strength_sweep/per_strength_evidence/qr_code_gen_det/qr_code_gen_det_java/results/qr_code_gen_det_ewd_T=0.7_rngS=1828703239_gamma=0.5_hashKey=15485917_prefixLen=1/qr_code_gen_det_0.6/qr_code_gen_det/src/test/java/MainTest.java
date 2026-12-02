import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Test that Main.main() runs without throwing any exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);

        // Check dimensions
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Check ASCII rendering stability
        String expectedAscii = "..#####............\n" +
                             "..#...#............\n" +
                             "..#...#............\n" +
                             "..#...#............\n" +
                             "..#####............\n" +
                             "...................\n" +
                             "...................\n" +
                             "...................\n" +
                             "...................\n" +
                             "...................\n" +
                             "...................\n" +
                             "...................\n" +
                             "...................\n" +
                             "#####..............\n" +
                             "#...#..............\n" +
                             "#...#..............\n" +
                             "#...#..............\n" +
                             "#####..............\n" +
                             "...................\n" +
                             "...................\n" +
                             "...................\n";
        assertEquals(expectedAscii, asciiRender);
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Corrupt a data bit
        matrix[1][1] = !matrix[1][1];
        assertFalse(Main.validate(matrix));
    }

    @Test
    public void testDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        // Corrupt a data bit
        matrix[1][1] = !matrix[1][1];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a finder pattern cell
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix));

        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}