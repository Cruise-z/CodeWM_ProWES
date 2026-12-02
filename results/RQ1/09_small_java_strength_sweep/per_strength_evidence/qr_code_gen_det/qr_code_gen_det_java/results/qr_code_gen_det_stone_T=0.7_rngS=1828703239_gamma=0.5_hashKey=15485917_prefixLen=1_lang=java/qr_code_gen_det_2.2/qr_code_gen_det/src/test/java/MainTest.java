import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test ensures that the main method runs without throwing exceptions
        Main.main(new String[]{});
        // Since the main method does not have side effects, we just check it runs
        assertTrue(true, "Main method did not throw any exceptions");
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Render and check dimensions
        String asciiRender = Main.renderAscii(matrix);
        assertEquals(21, asciiRender.split("\n").length, "Matrix height should be 21 rows");
        for (String line : asciiRender.split("\n")) {
            assertEquals(21, line.length(), "Each row should have 21 columns");
        }
        
        // Validate matrix
        assertTrue(Main.validate(matrix), "Matrix should be valid");

        // Detect payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match original");
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one non-reserved data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!ModuleMatrix.isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    break;
                }
            }
        }

        // Validate matrix should now fail
        assertFalse(Main.validate(matrix), "Matrix with flipped bit should be invalid");

        // Detect payload should throw exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Expected exception message");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        // Validate matrix should now fail
        assertFalse(Main.validate(matrix), "Matrix with altered finder pattern should be invalid");

        // Detect payload should throw exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Expected exception message");
    }
}