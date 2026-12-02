import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main.main does not produce any output or side effects, we just verify it completes successfully
    }

    @Test
    public void testRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(valid, "Matrix should be valid after encoding");
        assertEquals(payload, detectedPayload, "Decoded payload should match the original");
        assertNotNull(asciiRender, "ASCII rendering should not be null");
        assertFalse(asciiRender.isEmpty(), "ASCII rendering should not be empty");
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit (not in the reserved cells)
        matrix[8][8] = !matrix[8][8];

        boolean valid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        assertFalse(valid, "Matrix should be invalid after corrupting a data bit");
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell (top-left corner)
        matrix[1][1] = !matrix[1][1];

        boolean valid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        assertFalse(valid, "Matrix should be invalid after corrupting a finder pattern");
        assertEquals("Invalid matrix", exception.getMessage());
    }
}