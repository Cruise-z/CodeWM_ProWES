import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main() runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundtripEncodingDecoding() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Validate the matrix
        assertTrue(Main.validate(matrix));

        // Render the matrix to ASCII for stability check
        String ascii = Main.renderAscii(matrix);
        assertEquals(21 * 21 + 21, ascii.length(), "ASCII rendering should be 21 lines of 21 characters each");

        // Detect payload and check if it matches the original
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(originalPayload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Flip one data bit (not reserved)
        List<int[]> order = Main.ModuleMatrix.dataCellsOrder(matrix.length);
        int dataBitIndex = 0; // Choose first data bit, adjust as necessary
        int[] pos = order.get(dataBitIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];

        // Validate the matrix, expecting it to fail
        assertFalse(Main.validate(matrix), "Validation should fail due to corrupted data bit");

        // Attempt to detect payload, expecting IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("Invalid matrix"), "Expected message about invalid matrix");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Alter one cell in the top-left finder pattern
        int row = 0, col = 0;
        matrix[row][col] = !matrix[row][col];

        // Validate the matrix, expecting it to fail
        assertFalse(Main.validate(matrix), "Validation should fail due to corrupted finder pattern");

        // Attempt to detect payload, expecting IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("Invalid matrix"), "Expected message about invalid matrix");
    }
}