
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Call the main method which should execute without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length); // Check number of lines
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length()); // Check line length
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Invalid character in ASCII rendering: " + c);
            }
        }
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a non-reserved data bit
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(21);
        if (!dataCells.isEmpty()) {
            int[] pos = dataCells.get(0);
            matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]]; // Flip the bit
        }
        assertFalse(Main.validate(matrix)); // Should be invalid after corruption
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix); // Should throw exception on corruption
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0]; // Flip a cell in the top-left finder pattern
        assertFalse(Main.validate(matrix)); // Should be invalid after corruption
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix); // Should throw exception on corruption
        });
        assertNotNull(exception.getMessage());
    }
}