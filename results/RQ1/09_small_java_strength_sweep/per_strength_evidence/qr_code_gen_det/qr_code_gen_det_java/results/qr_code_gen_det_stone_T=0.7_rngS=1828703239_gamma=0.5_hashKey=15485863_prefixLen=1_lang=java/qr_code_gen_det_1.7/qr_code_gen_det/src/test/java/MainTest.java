import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test ensures that Main.main() runs without throwing any exceptions.
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedAscii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertEquals(payload, detectedPayload);
        assertFalse(renderedAscii.isEmpty());
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int row = 10, col = 10; // Assume this is a data cell

        // Flip a data cell
        matrix[row][col] = !matrix[row][col];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        int row = 3, col = 3;

        // Flip a cell in the finder pattern
        matrix[row][col] = !matrix[row][col];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage());
    }
}