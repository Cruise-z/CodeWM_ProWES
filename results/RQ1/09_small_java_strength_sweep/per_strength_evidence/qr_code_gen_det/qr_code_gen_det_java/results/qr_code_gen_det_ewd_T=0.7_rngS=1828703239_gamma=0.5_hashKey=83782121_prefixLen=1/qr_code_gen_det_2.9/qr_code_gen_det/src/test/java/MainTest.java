import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMain_SmokeRun() {
        Main.main(new String[]{});
        assertTrue(true, "Main method should run without exceptions.");
    }

    @Test
    void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload, "Roundtrip encode/detect should return original payload.");

        String asciiRendering = Main.renderAscii(matrix);
        assertTrue(asciiRendering.lines().count() == 21, "ASCII rendering should have 21 lines.");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix should be valid after encoding.");
    }

    @Test
    void testDataBitCorruption_Rejection() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a data bit
        matrix[2][2] = !matrix[2][2];

        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Corrupted matrix should cause detection to throw an exception.");

        assertFalse(Main.validate(matrix), "Corrupted matrix should not be valid.");
    }

    @Test
    void testFinderPatternCorruption_Rejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a finder pattern cell
        matrix[3][3] = !matrix[3][3];

        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Matrix with corrupted finder pattern should cause detection to throw an exception.");

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should not be valid.");
    }
}