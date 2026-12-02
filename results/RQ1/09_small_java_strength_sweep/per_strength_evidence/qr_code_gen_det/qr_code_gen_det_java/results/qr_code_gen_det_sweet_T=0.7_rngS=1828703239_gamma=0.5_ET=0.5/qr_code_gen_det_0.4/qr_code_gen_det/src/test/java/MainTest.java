import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRepresentation = Main.renderAscii(matrix);

        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Expected ASCII representation based on the payload "HELLO"
        String expectedAscii = "#......###.......\n" +
                              "######.#........#\n" +
                              "#.....#####.....#\n" +
                              "#.....#...#.....#\n" +
                              "#.....#####.....#\n" +
                              "######.#........#\n" +
                              "#......###.......\n" +
                              ".................\n" +
                              ".................\n" +
                              ".................\n" +
                              ".................\n" +
                              ".................\n" +
                              "#......###.......\n" +
                              "######.#........#\n" +
                              "#.....#####.....#\n" +
                              "#.....#...#.....#\n" +
                              "#.....#####.....#\n" +
                              "######.#........#\n" +
                              "#......###.......\n" +
                              ".................\n" +
                              ".................\n";

        assertEquals(expectedAscii, asciiRepresentation);
    }

    @Test
    public void testValidateAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        matrix[8][8] = !matrix[8][8];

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

        // Alter a finder pattern cell
        matrix[3][3] = !matrix[3][3];

        assertFalse(Main.validate(matrix));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        assertEquals("Invalid matrix", exception.getMessage());
    }
}