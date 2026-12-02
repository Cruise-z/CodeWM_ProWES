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
        assertEquals("#####.............\n" +
                     "#...#.............\n" +
                     "#...#.............\n" +
                     "#####.............\n" +
                     ".................\n" +
                     ".................\n" +
                     ".................\n" +
                     ".................\n" +
                     ".................\n" +
                     ".................\n" +
                     ".................\n" +
                     ".................\n" +
                     "#####.............\n" +
                     "#...#.............\n" +
                     "#...#.............\n" +
                     "#####.............\n" +
                     ".................\n" +
                     ".................\n" +
                     ".................\n" +
                     ".................\n" +
                     ".................",
                     Main.renderAscii(matrix));
    }

    @Test
    void testCorruption_RejectsModifiedDataBit() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Modify a data bit
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid QR code matrix", exception.getMessage());
    }

    @Test
    void testCorruption_RejectsModifiedFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Modify a bit in the top-left finder pattern
        matrix[3][2] = !matrix[3][2];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid QR code matrix", exception.getMessage());
    }
}