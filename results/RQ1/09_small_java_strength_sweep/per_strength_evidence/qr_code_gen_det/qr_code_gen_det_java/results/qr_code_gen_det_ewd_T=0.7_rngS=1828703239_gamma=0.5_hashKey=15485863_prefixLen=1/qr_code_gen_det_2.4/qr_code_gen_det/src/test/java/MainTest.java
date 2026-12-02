import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Test the main method to ensure it runs without exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testRoundtrip() {
        // Test the roundtrip of encoding and detecting payload
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        assertTrue(Main.validate(matrix));
        assertEquals(originalPayload, Main.detectPayload(matrix));
        assertEquals(".....................\n" +
                     ".....................\n" +
                     "#####....#####....#\n" +
                     "#...#...#...#...#\n" +
                     "#.###...#.###...#\n" +
                     "#.###...#.###...#\n" +
                     "#...#...#...#...#\n" +
                     "#####....#####....#\n" +
                     ".....................\n" +
                     ".....................\n" +
                     "#####.................\n" +
                     "#...#.................\n" +
                     "#.###.................\n" +
                     "#.###.................\n" +
                     "#...#.................\n" +
                     "#####.................\n" +
                     ".....................\n" +
                     ".....................\n" +
                     ".....................\n" +
                     ".....................\n" +
                     ".....................\n", Main.renderAscii(matrix));
    }

    @Test
    public void testDataBitCorruption() {
        // Test data bit corruption detection
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Flip a data bit
        matrix[5][5] = !matrix[5][5];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruption() {
        // Test finder pattern corruption detection
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Alter a finder pattern cell
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage());
    }
}