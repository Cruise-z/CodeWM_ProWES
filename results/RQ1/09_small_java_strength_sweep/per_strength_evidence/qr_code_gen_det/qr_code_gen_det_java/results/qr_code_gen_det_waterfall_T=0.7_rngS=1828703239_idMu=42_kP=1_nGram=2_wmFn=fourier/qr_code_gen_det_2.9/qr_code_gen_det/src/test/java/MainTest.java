import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Smoke test to ensure Main.main runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detected = Main.detectPayload(matrix);

        // Assert the ASCII rendering is as expected
        assertEquals("###########......\n" +
                     "#........#.....\n" +
                     "#.......#......\n" +
                     "#......#.......\n" +
                     "#.....#........\n" +
                     "#....#.........\n" +
                     "#...#..........\n" +
                     "#..#...........\n" +
                     "##.#...........\n" +
                     "###............\n" +
                     "####...........\n" +
                     "#####..........\n" +
                     "######.........\n" +
                     "#######........\n" +
                     "########.......\n" +
                     "#########......\n" +
                     "##########.....\n" +
                     "........#......\n" +
                     ".......#.......\n" +
                     "......#........\n" +
                     ".....#.........\n" +
                     "....#..........\n" +
                     "...", ascii);

        // Assert the matrix is valid
        assertTrue(isValid);

        // Assert the detected payload matches the original payload
        assertEquals(payload, detected);
    }

    @Test
    public void testCorruptionRejectionDataBit() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit (not a reserved cell)
        matrix[1][1] = !matrix[1][1];

        // Assert the matrix is invalid
        assertFalse(Main.validate(matrix));

        // Assert decoding throws IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    public void testCorruptionRejectionFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in a finder pattern
        matrix[2][2] = !matrix[2][2];

        // Assert the matrix is invalid
        assertFalse(Main.validate(matrix));

        // Assert decoding throws IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }
}