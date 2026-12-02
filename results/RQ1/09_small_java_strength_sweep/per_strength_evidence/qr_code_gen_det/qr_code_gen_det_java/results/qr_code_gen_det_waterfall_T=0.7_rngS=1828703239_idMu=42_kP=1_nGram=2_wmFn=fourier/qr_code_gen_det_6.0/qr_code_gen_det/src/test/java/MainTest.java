import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main.main does not perform any assertions or produce output, we simply call it
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(originalPayload, detectedPayload);
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        // Corrupt a data cell
        matrix[1][1] = !matrix[1][1];
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        // Corrupt a cell in the top-left finder pattern
        matrix[2][2] = !matrix[2][2];
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}