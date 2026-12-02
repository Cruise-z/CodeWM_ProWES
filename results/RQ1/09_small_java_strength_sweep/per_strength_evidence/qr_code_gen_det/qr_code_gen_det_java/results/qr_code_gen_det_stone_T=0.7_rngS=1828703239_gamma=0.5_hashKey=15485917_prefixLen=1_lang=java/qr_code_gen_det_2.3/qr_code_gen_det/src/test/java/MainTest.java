import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure main runs without throwing exceptions
        Main.main(new String[]{});
        assertTrue(true);  // If main completes without exception, test passes
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21 * 21 + 21, ascii.length());  // 21 rows with newline characters

        boolean valid = Main.validate(matrix);
        assertTrue(valid, "Matrix validation failed");

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixture, detectedPayload, "Payload mismatch after detection");
    }

    @Test
    public void testCorruptionRejectionDataBit() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip a data bit to corrupt the matrix
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    break;
                }
            }
        }

        boolean valid = Main.validate(matrix);
        assertFalse(valid, "Matrix should be invalid after data bit corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Expected IllegalArgumentException due to invalid matrix");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        boolean valid = Main.validate(matrix);
        assertFalse(valid, "Matrix should be invalid after finder pattern corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Expected IllegalArgumentException due to invalid matrix");
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 8 && col < 8) ||  // Top-left finder
               (row > 12 && col < 8) || // Top-right finder
               (row < 8 && col > 12);   // Bottom-left finder
    }
}