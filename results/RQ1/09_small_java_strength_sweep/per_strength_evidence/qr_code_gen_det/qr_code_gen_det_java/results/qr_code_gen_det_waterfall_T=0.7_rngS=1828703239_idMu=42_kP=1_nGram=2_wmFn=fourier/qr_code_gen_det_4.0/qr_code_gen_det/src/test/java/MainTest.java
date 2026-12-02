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
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        String asciiRendering = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        String decodedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        assertFalse(asciiRendering.isEmpty());
        assertEquals(originalPayload, decodedPayload);
    }

    @Test
    public void testCorruptionRejectionDataCell() {
        // Test that corrupting a data cell causes validation and decoding to fail
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        // Flip a data bit
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testCorruptionRejectionFinderPattern() {
        // Test that corrupting a finder pattern causes validation and decoding to fail
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        // Alter a cell in the top-left finder pattern
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}