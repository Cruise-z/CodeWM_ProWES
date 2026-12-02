import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main completes without throwing any exceptions.
        Main.main(new String[]{});
        // Since Main.main is deterministic and does not perform any I/O, we only need to verify it runs without errors.
    }

    @Test
    public void testRoundtripEncodeDetect() {
        // Encode a payload, then decode it to verify the round trip.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload, "Encoded and decoded payloads must match.");
    }

    @Test
    public void testASCIIRenderingStability() {
        // Verify that ASCII rendering produces consistent output.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(21, asciiRendering.split("\n").length, "ASCII rendering must have 21 lines.");
        assertTrue(asciiRendering.matches("[#.\\n]+"), "ASCII rendering must contain only '#' and '.', separated by '\\n'.");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        // Flip a non-reserved data bit and verify validation fails and detection throws an exception.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved bit (for simplicity, we know the exact position here)
        for (int i = 8; i < 21; i++) {
            for (int j = 8; j < 21; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix with flipped bit must be invalid.");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with flipped bit must throw IllegalArgumentException on detection.");
    }

    @Test
    public void testFinderCorruptionRejection() {
        // Modify a cell in a finder pattern and verify validation fails and detection throws an exception.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Modify a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern must be invalid.");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted finder pattern must throw IllegalArgumentException on detection.");
    }

    private boolean isReservedCell(int row, int col) {
        // Check if the cell is part of a finder pattern or quiet zone
        return (row <= 7 && col <= 7) ||  // Top-left
               (row <= 7 && col >= 14) || // Top-right
               (row >= 14 && col <= 7);   // Bottom-left
    }
}