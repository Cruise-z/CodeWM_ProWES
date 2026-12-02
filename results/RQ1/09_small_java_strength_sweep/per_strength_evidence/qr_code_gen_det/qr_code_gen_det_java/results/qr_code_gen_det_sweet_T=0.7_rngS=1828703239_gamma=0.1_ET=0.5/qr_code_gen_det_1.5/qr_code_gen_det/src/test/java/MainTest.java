import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(valid);
        assertEquals(payload, detectedPayload);
        assertFalse(ascii.isEmpty());
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        for (int i = 8; i < 21; i++) { // Skip reserved areas
            for (int j = 8; j < 21; j++) {
                matrix[i][j] = !matrix[i][j];
                boolean valid = Main.validate(matrix);
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit for next iteration
                matrix[i][j] = !matrix[i][j];
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell in the top-left corner
        matrix[0][0] = !matrix[0][0];
        boolean valid = Main.validate(matrix);
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        // Restore the bit
        matrix[0][0] = !matrix[0][0];

        // Alter a finder pattern cell in the top-right corner
        matrix[0][20] = !matrix[0][20];
        valid = Main.validate(matrix);
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        // Restore the bit
        matrix[0][20] = !matrix[0][20];

        // Alter a finder pattern cell in the bottom-left corner
        matrix[20][0] = !matrix[20][0];
        valid = Main.validate(matrix);
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}