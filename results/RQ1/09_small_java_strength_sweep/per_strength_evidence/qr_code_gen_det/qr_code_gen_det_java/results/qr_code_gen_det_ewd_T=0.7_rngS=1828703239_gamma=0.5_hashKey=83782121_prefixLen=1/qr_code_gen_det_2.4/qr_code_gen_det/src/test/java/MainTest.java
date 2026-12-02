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
        
        // Render the matrix to ASCII and verify the format
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, ascii.split("\n").length);
        
        // Detect the payload from the matrix
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a data bit in the matrix
        matrix[2][2] = !matrix[2][2];
        
        // Validate the corrupted matrix should fail
        assertFalse(Main.validate(matrix));
        
        // Detecting payload from corrupted matrix should throw an exception
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a cell in the top-left finder pattern
        matrix[3][3] = !matrix[3][3];
        
        // Validate the corrupted matrix should fail
        assertFalse(Main.validate(matrix));
        
        // Detecting payload from corrupted matrix should throw an exception
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}