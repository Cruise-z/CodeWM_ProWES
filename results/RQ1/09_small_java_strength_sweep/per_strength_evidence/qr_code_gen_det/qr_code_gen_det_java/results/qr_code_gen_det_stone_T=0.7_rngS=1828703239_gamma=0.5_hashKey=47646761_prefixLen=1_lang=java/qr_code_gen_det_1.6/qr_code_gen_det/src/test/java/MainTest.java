import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main to ensure it runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);

        String ascii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));

        // Assert ASCII rendering stability
        assertEquals("#######.....#####..........\n" +
                     "#....#....#.......#......#\n" +
                     "#....#....#.......#......#\n" +
                     "#....#....#.......#......#\n" +
                     "#######.....#####..........\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................\n" +
                     "...........................", ascii);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        matrix[8][8] = !matrix[8][8];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[3][3] = !matrix[3][3];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}