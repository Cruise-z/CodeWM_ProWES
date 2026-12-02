import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testSmokeRun() {
        // Run main to ensure it does not throw any exceptions
        Main.main(new String[]{});
    }

    @Test
    void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        String asciiRendering = Main.renderAscii(matrix);
        assertTrue(asciiRendering.length() > 0, "ASCII Rendering should be non-empty");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Encoded matrix should be valid");

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Decoded payload should match the original");
    }

    @Test
    void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (choose an arbitrary one)
        boolean[][] corruptedMatrix = Arrays.stream(matrix).map(boolArray -> boolArray.clone()).toArray(boolean[][]::new);
        corruptedMatrix[1][1] = !corruptedMatrix[1][1];

        boolean isValid = Main.validate(corruptedMatrix);
        assertFalse(isValid, "Corrupted matrix should be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        }, "Decoding corrupted matrix should throw IllegalArgumentException");
        assertTrue(exception.getMessage().contains("Matrix is invalid"));
    }

    @Test
    void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Modify one cell of the top-left finder pattern
        boolean[][] corruptedMatrix = Arrays.stream(matrix).map(boolArray -> boolArray.clone()).toArray(boolean[][]::new);
        corruptedMatrix[1][1] = !corruptedMatrix[1][1];

        boolean isValid = Main.validate(corruptedMatrix);
        assertFalse(isValid, "Corrupted matrix should be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        }, "Decoding corrupted matrix should throw IllegalArgumentException");
        assertTrue(exception.getMessage().contains("Matrix is invalid"));
    }
}