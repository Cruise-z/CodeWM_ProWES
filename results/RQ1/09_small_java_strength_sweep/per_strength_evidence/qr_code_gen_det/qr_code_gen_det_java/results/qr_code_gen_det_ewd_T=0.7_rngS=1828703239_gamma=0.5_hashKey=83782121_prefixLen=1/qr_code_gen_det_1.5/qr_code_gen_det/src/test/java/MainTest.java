import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedAscii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        
        assertEquals(payload, detectedPayload, "Detected payload should match the original");
        assertEquals(21, matrix.length, "Matrix height should be 21");
        assertEquals(21, matrix[0].length, "Matrix width should be 21");
        assertEquals(21 * 21, renderedAscii.split("\n").length, "Rendered ASCII should have 21 lines");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit in the matrix
        matrix[1][1] = !matrix[1][1];
        
        assertFalse(Main.validate(matrix), "Matrix should be invalid after bit corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detecting payload should fail on corrupted matrix");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter a cell in the top-left finder pattern
        matrix[3][3] = !matrix[3][3];
        
        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detecting payload should fail on corrupted matrix");
    }
}