import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain_smokeRun() {
        // This test ensures that Main.main() can run without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip_encodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));

        // Verify ASCII rendering dimensions
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testCorruption_dataCellFlip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a data bit in a non-reserved cell
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        List<int[]> dataCells = matrixGenerator.dataCellsOrder(21);
        int[] cellToCorrupt = dataCells.get(0);
        matrix[cellToCorrupt[1]][cellToCorrupt[0]] = !matrix[cellToCorrupt[1]][cellToCorrupt[0]];

        // Validate should fail due to corrupted bit
        assertFalse(Main.validate(matrix));

        // Detection should throw an exception
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(e.getMessage());
    }

    @Test
    public void testCorruption_finderPatternAlteration() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a cell in a finder pattern
        matrix[1][1] = !matrix[1][1];

        // Validate should fail due to corrupted finder pattern
        assertFalse(Main.validate(matrix));

        // Detection should throw an exception
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(e.getMessage());
    }
}