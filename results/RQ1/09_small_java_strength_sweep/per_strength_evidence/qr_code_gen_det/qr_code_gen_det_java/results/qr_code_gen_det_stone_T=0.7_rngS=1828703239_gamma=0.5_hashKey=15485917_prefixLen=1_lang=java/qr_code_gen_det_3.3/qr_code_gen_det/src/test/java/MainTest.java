import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        Main.main(new String[]{});
        // This is a smoke test to ensure main runs without throwing exceptions
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(ascii.length(), 421, "ASCII rendering must have 421 characters (21*21 + 20 newlines)");
        assertTrue(valid, "Matrix must be valid after encoding");
        assertEquals(fixture, detectedPayload, "Decoded payload must match the original");
    }

    @Test
    public void testCorruptionDataBit() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip a data bit (not part of finder pattern or quiet zones)
        matrix[8][8] = !matrix[8][8]; // Flip a non-reserved bit

        assertFalse(Main.validate(matrix), "Matrix must not be valid after corrupting a data bit");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Decoding a corrupted matrix must throw with a message");
    }

    @Test
    public void testFinderCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Alter a finder pattern bit
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix must not be valid after altering a finder pattern bit");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Decoding a matrix with corrupted finder pattern must throw with a message");
    }
}