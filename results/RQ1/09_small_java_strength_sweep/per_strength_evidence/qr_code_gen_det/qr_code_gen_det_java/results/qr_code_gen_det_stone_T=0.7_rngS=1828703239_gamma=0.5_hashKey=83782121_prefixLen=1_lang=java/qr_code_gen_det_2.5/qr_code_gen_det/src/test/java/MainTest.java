import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Call the main method and expect it to run without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTripEncodingDetection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Validate the generated matrix
        assertTrue(Main.validate(matrix));
        
        // Render the matrix to ASCII and verify dimensions and characters
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(21, asciiRendering.split("\n").length);
        
        // Detect the payload from the matrix
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a data bit
        matrix[2][2] = !matrix[2][2];
        
        // Validate the corrupted matrix should fail
        assertFalse(Main.validate(matrix));
        
        // Detecting payload from corrupted matrix should throw an exception
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a finder pattern cell
        matrix[3][3] = !matrix[3][3];
        
        // Validate the corrupted matrix should fail
        assertFalse(Main.validate(matrix));
        
        // Detecting payload from corrupted matrix should throw an exception
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }
}