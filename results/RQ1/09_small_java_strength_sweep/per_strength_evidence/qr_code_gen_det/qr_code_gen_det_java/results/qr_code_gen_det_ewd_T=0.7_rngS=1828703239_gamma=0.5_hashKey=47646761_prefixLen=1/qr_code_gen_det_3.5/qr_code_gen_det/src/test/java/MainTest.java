
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main does not throw any exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRendering() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, ascii.split("\n").length, "Matrix must be 21 lines tall.");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "CORRUPTED";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int dataSize = Main.SIZE * Main.SIZE - new Main.ModuleMatrix().dataCellsOrder(Main.SIZE).size();

        // Flip one bit in the matrix
        for (int i = 0; i < dataSize; i++) {
            int[] pos = new Main.ModuleMatrix().dataCellsOrder(Main.SIZE).get(i);
            matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];

            assertFalse(Main.validate(matrix), "Matrix with flipped data bit should be invalid.");
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.detectPayload(matrix),
                "Decoding matrix with flipped data bit should throw an exception."
            );
            assertNotNull(exception.getMessage(), "Exception message should be provided.");
            
            // Flip the bit back to original state before moving to next bit
            matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("VALID");

        for (int i = 0; i < 3; i++) {
            int x = (i == 1) ? Main.SIZE - Main.FINDER_PATTERN_SIZE : (i == 2) ? 0 : (Main.SIZE - Main.FINDER_PATTERN_SIZE);
            int y = (i == 1) ? (Main.SIZE - Main.FINDER_PATTERN_SIZE) : 0;

            // Find the center pixel of the current Finder Pattern and toggle it
            int centerX = x + Main.FINDER_PATTERN_SIZE / 2;
            int centerY = y + Main.FINDER_PATTERN_SIZE / 2;

            // Toggle the pixel
            matrix[centerY][centerX] = !matrix[centerY][centerX];

            assertFalse(Main.validate(matrix), "Matrix with flipped finder pattern bit should be invalid.");
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.detectPayload(matrix),
                "Decoding matrix with flipped finder pattern bit should throw an exception."
            );
            assertNotNull(exception.getMessage(), "Exception message should be provided.");

            // Toggle the pixel back to original state before moving to next Finder Pattern
            matrix[centerY][centerX] = !matrix[centerY][centerX];
        }
    }
}