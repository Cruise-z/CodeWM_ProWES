import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and ensure it completes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        // Check ASCII rendering for stability and dimensions
        String asciiRendering = Main.renderAscii(matrix);
        assertNotNull(asciiRendering);
        assertEquals(21, asciiRendering.split("\n").length);
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip one non-reserved data bit
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!(x <= 6 && y <= 6) && !(x >= 14 && y <= 6) && !(x <= 6 && y >= 14)) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Flip it back to original state for next iteration
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        // Restore the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        // Alter a cell in the top-right finder pattern
        matrix[0][20] = !matrix[0][20];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        // Restore the top-right finder pattern
        matrix[0][20] = !matrix[0][20];

        // Alter a cell in the bottom-left finder pattern
        matrix[20][0] = !matrix[20][0];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        // Restore the bottom-left finder pattern
        matrix[20][0] = !matrix[20][0];
    }
}