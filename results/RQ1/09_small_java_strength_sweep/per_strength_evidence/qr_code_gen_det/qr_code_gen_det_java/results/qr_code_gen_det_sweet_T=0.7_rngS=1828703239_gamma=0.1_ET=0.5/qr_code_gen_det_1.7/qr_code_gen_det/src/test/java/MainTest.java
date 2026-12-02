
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
            for (int j = 0; j < 21; j++) {
                if (!isReserved(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertFalse(Main.validate(matrix));
                    // Revert the change for the next iteration
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertFalse(Main.validate(matrix));

        // Revert the change
        matrix[0][0] = !matrix[0][0];

        // Alter a cell in the top-right finder pattern
        matrix[0][20] = !matrix[0][20];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertFalse(Main.validate(matrix));

        // Revert the change
        matrix[0][20] = !matrix[0][20];

        // Alter a cell in the bottom-left finder pattern
        matrix[20][0] = !matrix[20][0];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertFalse(Main.validate(matrix));
    }

    private boolean isReserved(int row, int col) {
        // Check if the cell is part of a finder pattern or quiet zone
        return (row < 8 && col < 8) || (row < 8 && col >= (21 - 8)) || (row >= (21 - 8) && col < 8);
    }
}