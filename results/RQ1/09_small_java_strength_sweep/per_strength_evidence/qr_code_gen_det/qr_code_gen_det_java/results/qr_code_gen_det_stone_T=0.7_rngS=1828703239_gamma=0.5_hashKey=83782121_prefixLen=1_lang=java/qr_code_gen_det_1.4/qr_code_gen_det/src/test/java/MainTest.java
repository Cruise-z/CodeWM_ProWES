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
        
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
        assertEquals(21, matrix.length, "Matrix height should be 21");
        assertEquals(21, matrix[0].length, "Matrix width should be 21");
        assertNotNull(renderedAscii, "ASCII rendering should not be null");
        assertFalse(renderedAscii.isEmpty(), "ASCII rendering should not be empty");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit to simulate corruption
        int flippedRow = 1; // Choose a row index not in reserved areas
        int flippedCol = 1; // Choose a column index not in reserved areas
        matrix[flippedRow][flippedCol] = !matrix[flippedRow][flippedCol];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after bit corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception should have a message");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter a cell in the top-left finder pattern to simulate corruption
        int corruptedRow = 1; // Inside the top-left finder pattern
        int corruptedCol = 1; // Inside the top-left finder pattern
        matrix[corruptedRow][corruptedCol] = !matrix[corruptedRow][corruptedCol];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder pattern corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception should have a message");
    }
}