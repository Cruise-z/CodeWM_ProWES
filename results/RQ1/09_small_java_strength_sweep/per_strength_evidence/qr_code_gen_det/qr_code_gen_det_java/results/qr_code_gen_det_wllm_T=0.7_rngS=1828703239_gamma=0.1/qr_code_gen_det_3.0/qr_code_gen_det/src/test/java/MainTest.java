
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Ensures that the main method runs without exceptions or side effects.
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertTrue(ascii.length() > 0);
        assertEquals(Main.ModuleMatrix.MATRIX_SIZE + "\n".repeat(Main.ModuleMatrix.MATRIX_SIZE - 1), ascii.replaceAll("[#.]", ""));
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt one data bit
        int corruptionRow = 9;
        int corruptionCol = 9;
        matrix[corruptionRow][corruptionCol] = !matrix[corruptionRow][corruptionCol];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt one finder pattern bit
        int corruptionRow = 4; // Inside the top-left finder pattern
        int corruptionCol = 4; // Inside the top-left finder pattern
        matrix[corruptionRow][corruptionCol] = !matrix[corruptionRow][corruptionCol];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}