import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Run the main method to ensure it completes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals("#######.....#####..........\n" +
                     "#.....#.....#...#..........\n" +
                     "######......###..........##\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "#.......................#\n" +
                     "######################...", ascii);
        assertTrue(isValid);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one bit that is not reserved
        matrix[5][5] = !matrix[5][5];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }
}