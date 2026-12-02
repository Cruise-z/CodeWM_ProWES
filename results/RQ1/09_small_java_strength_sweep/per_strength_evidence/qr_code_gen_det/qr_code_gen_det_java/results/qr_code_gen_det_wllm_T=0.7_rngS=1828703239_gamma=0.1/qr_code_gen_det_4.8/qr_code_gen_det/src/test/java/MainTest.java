
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("QR Code Generation and Detection Tests")
public class MainTest {

    @Test
    @DisplayName("Main should run without exceptions")
    public void testMainRunsWithoutExceptions() {
        // Invoke the main method, which encodes a message, decodes it, and validates it without side effects.
        Main.main(new String[0]);
    }

    @Test
    @DisplayName("Round trip encoding and decoding should result in the same payload")
    public void testRoundTripEncodingDecoding() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Original payload must match decoded payload");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII must not be null");
        assertFalse(ascii.isEmpty(), "Rendered ASCII must not be empty");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix must be valid");
    }

    @Test
    @DisplayName("Flipping one data bit should invalidate the matrix and cause detection failure")
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random valid data bit - choosing bit at data cells location 9 for demonstration
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataPositions = matrixHelper.dataCellsOrder(21);
        int[] cellToModify = dataPositions.get(9);
        matrix[cellToModify[0]][cellToModify[1]] = !matrix[cellToModify[0]][cellToModify[1]];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix with one flipped bit must be invalid");

        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.detectPayload(matrix),
            "Matrix with one flipped bit should cause detection failure"
        );
        assertNotNull(exception.getMessage(), "Exception message must not be null");
        assertFalse(exception.getMessage().isEmpty(), "Exception message must not be empty");
    }

    @Test
    @DisplayName("Modifying a finder pattern should invalidate the matrix and cause detection failure")
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Modify a cell in a finder pattern - modifying position (2, 4) in finder pattern at (0,0)
        matrix[2][4] = !matrix[2][4];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix with modified finder pattern must be invalid");

        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.detectPayload(matrix),
            "Matrix with modified finder pattern should cause detection failure"
        );
        assertNotNull(exception.getMessage(), "Exception message must not be null");
        assertFalse(exception.getMessage().isEmpty(), "Exception message must not be empty");
    }
}