import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        Main.main(new String[]{});
        // This is a smoke test to ensure the Main main() method runs without throwing exceptions.
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertNotNull(matrix, "Matrix should be created successfully");
        assertNotNull(ascii, "ASCII rendering should produce a string");
        assertTrue(valid, "Matrix should be valid after encoding");
        assertEquals(fixture, detectedPayload, "Decoded payload should match original input");
    }

    @Test
    public void testCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip one bit to corrupt the matrix
        matrix[0][0] = !matrix[0][0];

        boolean valid = Main.validate(matrix);
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> {
                Main.detectPayload(matrix);
            }
        );
        
        assertFalse(valid, "Corrupted matrix should be invalid");
        assertNotNull(exception.getMessage(), "Decoding corrupted matrix should throw with message");
    }

    @Test
    public void testFinderCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Alter a cell of the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        boolean valid = Main.validate(matrix);
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> {
                Main.detectPayload(matrix);
            }
        );
        
        assertFalse(valid, "Matrix with corrupted finder pattern should be invalid");
        assertNotNull(exception.getMessage(), "Decoding matrix with corrupted finder pattern should throw with message");
    }
}