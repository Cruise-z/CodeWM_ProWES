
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

        // Check ASCII rendering
        String renderedMatrix = Main.renderAscii(matrix);
        assertEquals(21, renderedMatrix.split("\n").length); // 21 lines
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        List<int[]> dataCells = new ModuleMatrix().dataCellsOrder(21);
        for (int[] cell : dataCells) {
            if (!matrix[cell[0]][cell[1]]) { // Ensure we change a black cell to white
                matrix[cell[0]][cell[1]] = true;
                break;
            }
        }

        assertFalse(Main.validate(matrix));
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        new FinderPattern().apply(matrix, 0, 0); // This should overwrite the existing finder pattern

        assertFalse(Main.validate(matrix));
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }
}