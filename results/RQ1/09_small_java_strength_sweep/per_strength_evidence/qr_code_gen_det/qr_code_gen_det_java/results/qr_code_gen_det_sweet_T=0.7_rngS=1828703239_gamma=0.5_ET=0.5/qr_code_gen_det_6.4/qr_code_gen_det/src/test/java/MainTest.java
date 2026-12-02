
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and ensure it completes without exceptions
        Main.main(new String[] {});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        String renderedMatrix = Main.renderAscii(matrix);
        assertNotNull(renderedMatrix);
        assertEquals(21, renderedMatrix.split("\n").length); // Ensure 21 lines
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a single data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        for (int[] cell : dataCells) {
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];
            try {
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit to ensure other tests are not affected
                matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];
                return; // Only need to flip one bit to trigger failure
            } finally {
                // Restore the bit in case of exception to ensure other tests are not affected
                matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];
            }
        }
        fail("Failed to trigger corruption detection by flipping a single data bit");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a single cell in a finder pattern
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        for (int[] cell : dataCells) {
            if (moduleMatrix.isReservedCell(cell[0], cell[1])) {
                matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];
                try {
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit to ensure other tests are not affected
                    matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];
                    return; // Only need to alter one bit to trigger failure
                } finally {
                    // Restore the bit in case of exception to ensure other tests are not affected
                    matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];
                }
            }
        }
        fail("Failed to trigger finder corruption detection by altering a single finder pattern cell");
    }
}