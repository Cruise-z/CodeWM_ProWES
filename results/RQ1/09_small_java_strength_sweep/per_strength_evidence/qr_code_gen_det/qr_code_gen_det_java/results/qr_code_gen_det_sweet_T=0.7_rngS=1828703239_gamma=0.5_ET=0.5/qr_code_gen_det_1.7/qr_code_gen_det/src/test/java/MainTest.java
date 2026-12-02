import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method to ensure it runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        // Validate the matrix
        assertTrue(Main.validate(matrix));

        // Render ASCII
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length); // 21 lines for 21x21 matrix
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        for (int[] position : new ModuleMatrix().dataCellsOrder(21)) {
            matrix[position[0]][position[1]] = !matrix[position[0]][position[1]];
            try {
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                break; // Only need to flip one bit to test
            } finally {
                // Revert the change to keep the matrix consistent for subsequent tests
                matrix[position[0]][position[1]] = !matrix[position[0]][position[1]];
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                matrix[r][c] = !matrix[r][c];
                try {
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    break; // Only need to alter one cell to test
                } finally {
                    // Revert the change to keep the matrix consistent for subsequent tests
                    matrix[r][c] = !matrix[r][c];
                }
            }
        }
    }
}