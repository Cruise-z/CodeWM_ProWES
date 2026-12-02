import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain_smokeRun() {
        // This test ensures that Main.main() can run without throwing any exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip_encodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        // Verify ASCII rendering dimensions
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
        }

        // Verify round-trip correctness
        assertTrue(valid);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testCorruption_dataCellFlip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data cell (ensure it's not a reserved cell)
        List<int[]> dataCells = new ModuleMatrix().dataCellsOrder(21);
        int[] cellToCorrupt = dataCells.get(0);
        matrix[cellToCorrupt[0]][cellToCorrupt[1]] = !matrix[cellToCorrupt[0]][cellToCorrupt[1]];

        // Validate should fail
        assertFalse(Main.validate(matrix));

        // Detection should throw
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testCorruption_finderPatternAlteration() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in a finder pattern (top-left corner)
        matrix[1][1] = !matrix[1][1];

        // Validate should fail
        assertFalse(Main.validate(matrix));

        // Detection should throw
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    private static class ModuleMatrix {
        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            int quietZone = 1;
            int finderSize = 7;

            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if ((x < finderSize + quietZone || x >= size - finderSize - quietZone)
                            && (y < finderSize + quietZone || y >= size - finderSize - quietZone)) {
                        continue;
                    }
                    cells.add(new int[]{x, y});
                }
            }

            return cells;
        }
    }
}