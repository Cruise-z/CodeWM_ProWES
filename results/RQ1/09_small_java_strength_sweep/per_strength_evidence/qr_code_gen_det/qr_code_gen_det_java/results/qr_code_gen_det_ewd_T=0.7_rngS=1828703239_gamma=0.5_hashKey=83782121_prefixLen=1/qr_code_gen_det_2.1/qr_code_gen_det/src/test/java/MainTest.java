import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Render the matrix to ensure stability and dimensions
        String ascii = Main.renderAscii(matrix);
        assertEquals(21 * 22, ascii.length()); // 21 lines, each ending with '\n'

        // Validate the matrix
        assertTrue(Main.validate(matrix));

        // Detect the payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testCorruptionDataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a data cell
        matrix[1][1] = !matrix[1][1];
        
        // Validate the matrix after corruption
        assertFalse(Main.validate(matrix));

        // Attempt to detect the payload
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testCorruptionFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a finder pattern cell
        matrix[3][3] = !matrix[3][3];
        
        // Validate the matrix after corruption
        assertFalse(Main.validate(matrix));

        // Attempt to detect the payload
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}