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
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixture, detectedPayload);

        // Validate the matrix
        assertTrue(Main.validate(matrix));

        // Render ASCII and check dimensions
        String ascii = Main.renderAscii(matrix);
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testCorruptionRejectionDataCell() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Flip one non-reserved data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!new ModuleMatrix().isReserved(i, j)) {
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
    public void testCorruptionRejectionFinderPattern() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Alter a finder pattern cell
        FinderPattern fp = new FinderPattern();
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                // Top-left finder pattern
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Revert the change for next iteration
                matrix[i][j] = !matrix[i][j];

                // Top-right finder pattern
                matrix[i][21 - 7 + j] = !matrix[i][21 - 7 + j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Revert the change for next iteration
                matrix[i][21 - 7 + j] = !matrix[i][21 - 7 + j];

                // Bottom-left finder pattern
                matrix[21 - 7 + i][j] = !matrix[21 - 7 + i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Revert the change for next iteration
                matrix[21 - 7 + i][j] = !matrix[21 - 7 + i][j];
            }
        }
    }
}