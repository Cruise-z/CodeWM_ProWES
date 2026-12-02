import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRepresentation = Main.renderAscii(matrix);

        // Check dimensions
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Check ASCII rendering
        assertNotNull(asciiRepresentation);
        assertEquals(21, asciiRepresentation.split("\n").length);
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Validate should return true for correctly encoded matrix
        assertTrue(Main.validate(matrix));

        // Flip a data bit to invalidate the matrix
        matrix[8][8] = !matrix[8][8];
        assertFalse(Main.validate(matrix));
    }

    @Test
    public void testDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Detect should return the original payload
        assertEquals(payload, Main.detectPayload(matrix));

        // Flip a data bit to corrupt the matrix
        matrix[8][8] = !matrix[8][8];
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        // Validate should return false after corruption
        assertFalse(Main.validate(matrix));

        // Detection should throw an exception after corruption
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}