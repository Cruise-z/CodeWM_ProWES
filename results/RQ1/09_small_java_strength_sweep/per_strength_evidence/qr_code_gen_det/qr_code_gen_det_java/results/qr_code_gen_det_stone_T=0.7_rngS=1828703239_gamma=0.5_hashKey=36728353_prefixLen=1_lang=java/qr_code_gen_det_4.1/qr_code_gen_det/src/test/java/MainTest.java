import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testSmokeRun() {
        // Run main to ensure it does not throw any exceptions
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should run without exceptions", e);
        }
    }

    @Test
    void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Validate the generated matrix
        assertTrue(Main.validate(matrix));
        
        // Render the ASCII representation for stability check
        String asciiRendering = Main.renderAscii(matrix);
        assertTrue(asciiRendering.length() > 0);
        
        // Detect the payload and compare with the original
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (avoid reserved cells)
        boolean[][] corruptedMatrix = Arrays.stream(matrix).map(a -> a.clone()).toArray(boolean[][]::new);
        
        int flippedRow = 8; // Example of non-reserved row
        int flippedCol = 8; // Example of non-reserved column
        corruptedMatrix[flippedRow][flippedCol] = !corruptedMatrix[flippedRow][flippedCol];
        
        // Validate the corrupted matrix should fail
        assertFalse(Main.validate(corruptedMatrix));
        
        // Detecting payload on corrupted matrix should throw exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        });
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }

    @Test
    void testFinderCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one finder cell (specifically top-left finder for simplicity)
        boolean[][] corruptedMatrix = Arrays.stream(matrix).map(a -> a.clone()).toArray(boolean[][]::new);
        
        int flippedRow = 3; // Example of finder cell row
        int flippedCol = 3; // Example of finder cell column
        corruptedMatrix[flippedRow][flippedCol] = !corruptedMatrix[flippedRow][flippedCol];
        
        // Validate the corrupted matrix should fail
        assertFalse(Main.validate(corruptedMatrix));
        
        // Detecting payload on corrupted matrix should throw exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        });
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }
}