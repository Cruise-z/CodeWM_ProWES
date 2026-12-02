import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Ensure the main method runs without exceptions or side effects
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length); // Check for 21 lines
    }

    @Test
    public void testCorruptionRejectionDataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip a data bit to introduce corruption
        for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            for (int i = pos[0] + 8; i < pos[0] + 14; i++) { // Avoid flipping reserved cells
                for (int j = pos[1] + 8; j < pos[1] + 14; j++) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore bit for next test
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Alter a finder pattern cell to introduce corruption
        for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            for (int i = pos[0]; i < pos[0] + 7; i++) {
                for (int j = pos[1]; j < pos[1] + 7; j++) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore bit for next test
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }
}