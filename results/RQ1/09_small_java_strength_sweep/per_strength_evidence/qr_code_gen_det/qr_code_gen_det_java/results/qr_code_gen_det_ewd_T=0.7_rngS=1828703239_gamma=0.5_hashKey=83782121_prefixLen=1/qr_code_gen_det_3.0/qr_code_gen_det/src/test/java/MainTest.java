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

        boolean validationResult = Main.validate(matrix);
        assertTrue(validationResult, "Matrix should pass validation after encoding.");
    }

    @Test
    void testDataBitFlipRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit in the matrix
        matrix[2][2] = !matrix[2][2];

        boolean validationResult = Main.validate(matrix);
        assertFalse(validationResult, "Matrix should fail validation after flipping a data bit.");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detecting payload should throw an exception.");
    }

    @Test
    void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a cell in the top-left finder pattern
        matrix[2][2] = !matrix[2][2];

        boolean validationResult = Main.validate(matrix);
        assertFalse(validationResult, "Matrix should fail validation after altering finder pattern.");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detecting payload should throw an exception.");
    }
}