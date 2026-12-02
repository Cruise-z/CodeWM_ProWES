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
        // Test encoding and decoding a short payload
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testAsciiRenderingStability() {
        // Test ASCII rendering produces expected output
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        // Expected output based on the deterministic nature of encoding
        String expectedAscii =
            "###########......\n" +
            "#........#.....\n" +
            "#.######.#.....\n" +
            "#.######.#.....\n" +
            "#.######.#.....\n" +
            "#........#.....\n" +
            "###########......\n" +
            "................#\n" +
            "................#\n" +
            "................#\n" +
            "................#\n" +
            "................#\n" +
            "......###########\n" +
            ".....#........#\n" +
            ".....#.######.#\n" +
            ".....#.######.#\n" +
            ".....#.######.#\n" +
            ".....#........#\n" +
            "......###########\n" +
            "................#\n" +
            "................#\n" +
            "................#\n" +
            "................#\n" +
            "................#\n";
        assertEquals(expectedAscii, ascii);
    }

    @Test
    public void testCorruptionRejectionDataCell() {
        // Test that corrupting a data cell causes validation to fail and decoding to throw
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a data bit, ensuring it's not a reserved cell
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testCorruptionRejectionFinderPattern() {
        // Test that corrupting a finder pattern causes validation to fail and decoding to throw
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a cell in a finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }
}