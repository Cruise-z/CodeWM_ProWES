import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(21, asciiRendering.split("\n").length, "ASCII rendering must have 21 lines");

        assertTrue(Main.validate(matrix), "Matrix must be valid after encoding");
        
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload, "Decoded payload must match original");
    }

    @Test
    public void testDataBitCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix), "Matrix must be invalid after data bit corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception must have a message");
    }

    @Test
    public void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a finder pattern
        matrix[3][3] = !matrix[3][3];

        assertFalse(Main.validate(matrix), "Matrix must be invalid after finder pattern corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception must have a message");
    }
}