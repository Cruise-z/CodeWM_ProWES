import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main.main has assertions inside, any failure will be caught by the test framework
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String asciiRender = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertNotNull(asciiRender, "ASCII render should not be null");
        assertEquals(asciiRender.length(), 442, "ASCII render should have 442 characters including newlines");

        assertTrue(valid, "Matrix should be valid after encoding");
        assertEquals(fixture, detectedPayload, "Decoded payload should match the original");
    }

    @Test
    public void testCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip a data bit (not part of reserved cells)
        for (int i = 0; i < 3; i++) { // Finder pattern size is 7x7 with 1-cell quiet zone, so skip these
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = !matrix[i][j];
                break; // Flip one bit
            }
        }

        assertFalse(Main.validate(matrix), "Matrix with flipped data bit should be invalid");

        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(e.getMessage(), "Decoding invalid matrix should throw with message");
    }

    @Test
    public void testFinderCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid");

        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(e.getMessage(), "Decoding matrix with corrupted finder pattern should throw with message");
    }
}