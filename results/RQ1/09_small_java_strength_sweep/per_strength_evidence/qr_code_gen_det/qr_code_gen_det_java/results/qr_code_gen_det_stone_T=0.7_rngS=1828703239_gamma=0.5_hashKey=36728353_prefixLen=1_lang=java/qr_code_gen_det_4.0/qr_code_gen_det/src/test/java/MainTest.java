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
        assertTrue(isValid, "Generated matrix should be valid");

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Decoded payload should match the original");
    }

    @Test
    void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (choose an arbitrary bit position)
        int flippedRow = 5;
        int flippedCol = 5;
        boolean oldValue = matrix[flippedRow][flippedCol];
        matrix[flippedRow][flippedCol] = !oldValue;

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Modified matrix should be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Decoding invalid matrix should throw");

        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }

    @Test
    void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Modify a FinderPattern cell (choose an arbitrary position within a FinderPattern)
        int flippedRow = 3;
        int flippedCol = 3;
        boolean oldValue = matrix[flippedRow][flippedCol];
        matrix[flippedRow][flippedCol] = !oldValue;

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Modified matrix should be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Decoding invalid matrix should throw");

        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }
}