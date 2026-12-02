import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMain_SmokeRun_ReturnsNormally() {
        Main.main(new String[]{});
    }

    @Test
    void testRoundTrip_EncoderDecoder_Successful() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));
        String decodedPayload = Main.detectPayload(matrix);
        
        assertEquals(payload, decodedPayload);
    }

    @Test
    void testCorruption_Rejects_DataBitFlip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit (assuming the first data cell is at position (8, 0))
        matrix[8][1] = !matrix[8][1];
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid QR matrix", exception.getMessage());
    }

    @Test
    void testCorruption_Rejects_FinderPatternAlteration() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter the center cell of the bottom-left finder pattern (assuming center at (21-8, 1+3) = (13, 4))
        matrix[13][4] = !matrix[13][4];
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid QR matrix", exception.getMessage());
    }

    @Test
    void testRenderAscii_CorrectOutput_Stability() {
        String payload = "TEST";
        boolean[][] matrix = {
            {true, false, true, false, true},
            {false, true, false, true, false},
            {true, false, true, false, true},
            {false, true, false, true, false},
            {true, false, true, false, true}
        };

        String asciiRendering = Main.renderAscii(matrix);
        
        String expected =
              "#.#.#\n" +
              ".#.#.\n" +
              "#.#.#\n" +
              ".#.#.\n" +
              "#.#.#\n";
        assertEquals(expected, asciiRendering);
    }
}