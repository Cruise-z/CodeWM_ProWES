
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Call the main method which should execute without exceptions or side effects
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
        assertEquals(21, ascii.split("\n").length); // Ensure 21 lines
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length()); // Ensure each line has 21 characters
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Unexpected character in ASCII rendering: " + c);
            }
        }
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "DATA";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(21);
        if (!dataCells.isEmpty()) {
            int[] cell = dataCells.get(0);
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Flip the bit
        }

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        FinderPattern fp = new FinderPattern();
        List<int[]> quietZone = fp.quietZoneCells(0, 0);
        if (!quietZone.isEmpty()) {
            int[] cell = quietZone.get(0);
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Flip the bit
        }

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}