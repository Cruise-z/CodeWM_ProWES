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
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII string should not be null");
        assertEquals(21, ascii.split("\n").length, "ASCII string should have 21 lines");
    }

    @Test
    public void testCorruption_dataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int bitIndex = 0; // Flip the first bit

        // Flip a bit in a data cell
        List<int[]> dataCells = new ModuleMatrix().dataCellsOrder(21);
        int[] cell = dataCells.get(bitIndex);
        matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];

        boolean valid = Main.validate(matrix);
        assertFalse(valid, "Matrix should be invalid after data corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "detectPayload should throw IllegalArgumentException on invalid matrix");
    }

    @Test
    public void testCorruption_finderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int x = 0;
        int y = 0; // Finder pattern at top-left corner

        // Alter a cell in a finder pattern
        matrix[x][y] = !matrix[x][y];

        boolean valid = Main.validate(matrix);
        assertFalse(valid, "Matrix should be invalid after finder pattern corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "detectPayload should throw IllegalArgumentException on invalid matrix");
    }

    private static class ModuleMatrix {
        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new java.util.ArrayList<>();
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