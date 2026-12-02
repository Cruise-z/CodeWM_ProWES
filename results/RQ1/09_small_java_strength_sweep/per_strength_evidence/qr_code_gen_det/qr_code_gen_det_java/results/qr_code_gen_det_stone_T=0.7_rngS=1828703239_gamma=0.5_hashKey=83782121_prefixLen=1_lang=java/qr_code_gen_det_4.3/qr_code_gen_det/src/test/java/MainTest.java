import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMain_SmokeRun_ReturnsNormally() {
        Main.main(new String[]{});
    }

    @Test
    void testRoundTrip_EncoderDecoder_ReturnOriginalPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
        assertEquals("""
                     ###########....###########
                     #.....#.....#.#.....#.....#
                     #.....#.....#.#.....#.....#
                     ###########....###########
                     ...............#.............
                     ...............#.............
                     ...............#.............
                     ...............#.............
                     ...............#.............
                     ...............#.............
                     ...............#.............
                     ...............#.............
                     ###########....###########
                     #.....#.....#.#.....#.....#
                     #.....#.....#.#.....#.....#
                     ###########....###########
                     .........................""", Main.renderAscii(matrix).strip());
    }

    @Test
    void testDataBitFlip_Corruption_RejectsInvalidPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    void testFinderPatternCorruption_Corruption_RejectsInvalidPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a corner of one of the finders
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}