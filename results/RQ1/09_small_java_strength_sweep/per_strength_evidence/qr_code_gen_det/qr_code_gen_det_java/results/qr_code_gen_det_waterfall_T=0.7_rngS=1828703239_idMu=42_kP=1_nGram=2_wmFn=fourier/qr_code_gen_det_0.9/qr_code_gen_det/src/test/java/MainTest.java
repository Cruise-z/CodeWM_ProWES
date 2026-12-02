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
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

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
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!ModuleMatrix.isReserved(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    matrix[i][j] = !matrix[i][j]; // Revert the change
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j];
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                matrix[i][j] = !matrix[i][j]; // Revert the change
            }
        }

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][14 + j] = !matrix[i][14 + j];
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                matrix[i][14 + j] = !matrix[i][14 + j]; // Revert the change
            }
        }

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[14 + i][j] = !matrix[14 + i][j];
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                matrix[14 + i][j] = !matrix[14 + i][j]; // Revert the change
            }
        }
    }
}