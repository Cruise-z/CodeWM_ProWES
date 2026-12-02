
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects
        Main.main(new String[]{}); // No arguments expected for Main.main()
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);
        assertNotNull(matrix, "Matrix should not be null");
        assertEquals(21, matrix.length, "Matrix must be 21x21");
        for (boolean[] row : matrix) {
            assertEquals(21, row.length, "Each row must contain 21 cells");
        }

        String renderedMatrix = Main.renderAscii(matrix);
        assertNotNull(renderedMatrix, "Rendered ascii should not be null");
        assertEquals(21, renderedMatrix.split("\n").length, "Rendered ascii must contain 21 lines");
    }

    @Test
    public void testValidateMatrix() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding");

        // Flipping a single data bit to invalidate the matrix
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        for (int[] cell : dataCells) {
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Flip first data cell
            assertFalse(Main.validate(matrix), "Matrix should be invalid after flipping a single data bit");
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Restore original value
        }
    }

    @Test
    public void testDetectPayload() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixturePayload, detectedPayload, "Detected payload must match the original fixure payload after encoding/decoding");
    }

    @Test
    public void testDetectionWithCorruptedMatrix() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Flipping a single data bit to corrupt the matrix
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        for (int[] cell : dataCells) {
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Flip first data cell
            try {
                Main.detectPayload(matrix);
                fail("IllegalArgumentException should be thrown for corrupted matrix");
            } catch (IllegalArgumentException e) {
                // Expected exception thrown
            }
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Restore original value
        }
    }

    @Test
    public void testDetectionWithModifiedFinderPattern() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Modifying one of the finder patterns in the matrix
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                if (r == 0 || r == 6 || c == 0 || c == 6 || 
                    (r == 1 && (c == 1 || c == 5)) || 
                    (r == 2 && (c == 2 || c == 4)) || 
                    (r == 3 && c == 3) || 
                    (r == 4 && (c == 2 || c == 4)) || 
                    (r == 5 && (c == 1 || c == 5))) {
                    matrix[r][c] = !matrix[r][c]; // Flip corner pixel

                    try {
                        Main.detectPayload(matrix);
                        fail("IllegalArgumentException should be thrown for corrupted matrix with modified finder pattern");
                    } catch (IllegalArgumentException e) {
                        // Expected exception thrown
                    }

                    matrix[r][c] = !matrix[r][c]; // Restore original value
                }
            }
        }
    }
}