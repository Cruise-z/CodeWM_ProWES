import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundtripEncodeDetect() {
        // Test encoding and detecting a payload
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRenderingStability() {
        // Test ASCII rendering for stability and dimensions
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(21, asciiRendering.split("\n").length);
        assertEquals(21, asciiRendering.split("\n")[0].length());
    }

    @Test
    public void testDataCorruptionRejection() {
        // Flip one data bit and expect validation to fail and detection to throw
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Find a non-reserved cell to flip
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!ModuleMatrix.isReservedCell(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix));
                    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                        Main.detectPayload(matrix);
                    });
                    assertEquals("Invalid matrix", exception.getMessage());
                    // Flip it back to continue checking other cells
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        // Alter a finder pattern cell and expect validation to fail and detection to throw
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter the top-left finder pattern
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix));
                Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                    Main.detectPayload(matrix);
                });
                assertEquals("Invalid matrix", exception.getMessage());
                // Flip it back to continue checking other cells
                matrix[y][x] = !matrix[y][x];
            }
        }
    }
}