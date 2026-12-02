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
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));

        // Verify ASCII rendering dimensions and stability
        String expectedAscii = 
            "#####.#..#.............\n" +
            "#....#...#.............\n" +
            "#####...#.............\n" +
            ".....................\n" +
            ".....................\n" +
            ".....................\n" +
            ".....................\n" +
            ".....................\n" +
            ".....................\n" +
            ".....................\n" +
            ".....................\n" +
            ".....................\n" +
            "#####..............##\n" +
            "#....#.............#\n" +
            "#####.............#\n" +
            ".....................\n" +
            ".....................\n" +
            ".....................\n" +
            ".....................\n" +
            ".....................\n" +
            ".....................";
        assertEquals(expectedAscii, ascii);
    }

    @Test
    public void testCorruption_dataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data cell
        matrix[10][10] = !matrix[10][10];

        assertFalse(Main.validate(matrix));
        Exception e = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Checksum mismatch", e.getMessage());
    }

    @Test
    public void testCorruption_finderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter a cell in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        Exception e = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", e.getMessage());
    }
}