
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects.
        Main.main(new String[]{}); // No arguments required as per design
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        // Encode a sample payload and convert the matrix to ASCII
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);

        // Verify dimensions
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Verify ASCII rendering
        assertNotNull(renderedMatrix);
        assertEquals(21, renderedMatrix.split("\n").length); // 21 lines
        for (String line : renderedMatrix.split("\n")) {
            assertEquals(21, line.length()); // 21 characters per line
        }
    }

    @Test
    public void testMatrixValidationAndDecode() {
        // Encode payload and verify matrix validity and decoding
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Validate matrix
        assertTrue(Main.validate(matrix));

        // Decode matrix
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testCorruptionRejection() {
        // Encode payload
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one data bit
        for (int[] cell : new ModuleMatrix().dataCellsOrder(21)) {
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Flip first data bit
            break;
        }

        // Validate matrix should fail
        assertFalse(Main.validate(matrix));

        // Decoding should throw IllegalArgumentException
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        // Encode payload
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one bit in a finder pattern
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                matrix[r][c] = !matrix[r][c]; // Flip first bit in top-left finder
                break;
            }
        }

        // Validate matrix should fail
        assertFalse(Main.validate(matrix));

        // Decoding should throw IllegalArgumentException
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}