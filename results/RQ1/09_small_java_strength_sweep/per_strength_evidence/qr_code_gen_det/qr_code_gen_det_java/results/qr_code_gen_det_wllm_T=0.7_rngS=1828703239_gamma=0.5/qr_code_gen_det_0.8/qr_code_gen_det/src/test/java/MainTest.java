import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Ensure the main method runs without exceptions or side effects
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedAscii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload);
        assertEquals(21, matrix.length); // Check matrix dimensions
        assertEquals(21, matrix[0].length); // Check matrix dimensions
        assertFalse(renderedAscii.isEmpty()); // Ensure ASCII rendering is not empty
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        for (int[] position : new ModuleMatrix(21).dataCellsOrder()) {
            matrix[position[0]][position[1]] = !matrix[position[0]][position[1]];
            break; // Flip only one bit for the test
        }

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(matrix, 0, 0); // Reapply the top-left finder pattern to corrupt it

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}