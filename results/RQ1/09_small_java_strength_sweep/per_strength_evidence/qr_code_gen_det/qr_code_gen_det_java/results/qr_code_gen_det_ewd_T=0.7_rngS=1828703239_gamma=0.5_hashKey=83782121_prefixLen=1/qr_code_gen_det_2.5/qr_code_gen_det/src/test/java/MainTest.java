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
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding");

        // Detect the payload from the matrix
        String detectedPayload = Main.detectPayload(matrix);
        
        assertEquals(payload, detectedPayload, "Detected payload should match the original");
    }

    @Test
    public void testCorruptionRejectionDataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Introduce corruption by flipping a data bit
        matrix[1][1] = !matrix[1][1];
        
        assertFalse(Main.validate(matrix), "Matrix should be invalid after bit corruption");
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detecting payload should throw an exception after bit corruption");
    }

    @Test
    public void testCorruptionRejectionFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Introduce corruption by altering a finder pattern cell
        matrix[3][3] = !matrix[3][3];
        
        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder pattern corruption");
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detecting payload should throw an exception after finder pattern corruption");
    }
}