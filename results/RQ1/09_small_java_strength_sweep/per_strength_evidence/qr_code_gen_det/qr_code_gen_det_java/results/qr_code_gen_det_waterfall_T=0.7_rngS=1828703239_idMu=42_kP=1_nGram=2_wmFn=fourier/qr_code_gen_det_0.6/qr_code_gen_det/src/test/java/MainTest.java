import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Smoke test to ensure Main.main runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedAscii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload);
        assertEquals(21, renderedAscii.split("\n").length); // Ensure 21 lines
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!ModuleMatrix.isReserved(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Revert the change for next iteration
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        FinderPattern pattern = new FinderPattern();
        for (int i = 0; i < ModuleMatrix.FINDER_PATTERN_SIZE; i++) {
            for (int j = 0; j < ModuleMatrix.FINDER_PATTERN_SIZE; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Revert the change for next iteration
                matrix[i][j] = !matrix[i][j];
            }
        }
    }
}