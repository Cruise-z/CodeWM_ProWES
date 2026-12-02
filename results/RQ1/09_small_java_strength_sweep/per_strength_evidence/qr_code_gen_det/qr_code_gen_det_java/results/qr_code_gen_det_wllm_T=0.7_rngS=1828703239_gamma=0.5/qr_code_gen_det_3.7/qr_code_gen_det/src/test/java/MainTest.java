
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    @Test
    public void testMainSmokeRun() {
        // This test ensures Main.main runs without exceptions or side effects
        Main.main(new String[]{}); // Call the main method without any arguments
        // No assertions needed as the method should simply execute without errors
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload does not match the original");
    }

    @Test
    public void testASCIIRenderingStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);

        // Check dimensions (21 lines)
        String[] lines = renderedMatrix.split("\n");
        assertEquals(21, lines.length, "Rendered matrix does not have exactly 21 lines");

        // Check each line has exactly 21 characters
        for (String line : lines) {
            assertEquals(21, line.length(), "Each rendered line does not have exactly 21 characters");

            // Check each character is either '#' or '.'
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Rendered character must be either '#' or '.'");
            }
        }
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "PAYLOAD";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip a single data bit (ensure it's a non-reserved cell)
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        assertFalse(order.isEmpty());
        int[] pos = order.get(0);
        matrix[pos[1]][pos[0]] = !matrix[pos[1]][pos[0]];

        assertFalse(Main.validate(matrix));

        // Ensure detection throws an IllegalArgumentException
        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.detectPayload(matrix),
                "Expected IllegalArgumentException due to matrix corruption"
        );
        assertNotNull(exception.getMessage(), "Exception message is null");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Alter a finder pattern cell
        // For simplicity, alter the center cell of the top-left finder pattern
        matrix[3][3] = !matrix[3][3]; // This should be within the finder pattern

        assertFalse(Main.validate(matrix));

        // Ensure detection throws an IllegalArgumentException
        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.detectPayload(matrix),
                "Expected IllegalArgumentException due to finder pattern corruption"
        );
        assertNotNull(exception.getMessage(), "Exception message is null");
    }
}