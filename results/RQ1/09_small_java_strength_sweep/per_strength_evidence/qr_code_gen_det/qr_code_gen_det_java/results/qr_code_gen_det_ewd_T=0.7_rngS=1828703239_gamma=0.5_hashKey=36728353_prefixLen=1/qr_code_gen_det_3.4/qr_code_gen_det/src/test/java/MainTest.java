import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Ensure that the main method runs without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Validate the generated matrix
        assertTrue(Main.validate(matrix));
        
        // Render the ASCII representation for visual inspection
        String asciiRendering = Main.renderAscii(matrix);
        assertFalse(asciiRendering.isEmpty());

        // Detect the payload from the matrix
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit in the matrix
        List<int[]> cells = new ModuleMatrix().dataCellsOrder(Main.MATRIX_SIZE);
        if (!cells.isEmpty()) {
            int[] coord = cells.get(0);
            matrix[coord[0]][coord[1]] = !matrix[coord[0]][coord[1]];
        }

        // Validate the corrupted matrix should fail
        assertFalse(Main.validate(matrix));

        // Detecting payload from the corrupted matrix should throw an exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Modify a corner of the top-left finder pattern
        int topLeftFinderX = 0;
        int topLeftFinderY = 0;

        if (topLeftFinderX + Main.FINDER_PATTERN_SIZE < Main.MATRIX_SIZE && 
            topLeftFinderY + Main.FINDER_PATTERN_SIZE < Main.MATRIX_SIZE) {
            for (int row = topLeftFinderX; row < topLeftFinderX + Main.FINDER_PATTERN_SIZE; row++) {
                for (int col = topLeftFinderY; col < topLeftFinderY + Main.FINDER_PATTERN_SIZE; col++) {
                    matrix[row][col] = !matrix[row][col];
                    break; // Modify only one bit to cause a corruption
                }
            }
        }

        // Validate the corrupted matrix should fail
        assertFalse(Main.validate(matrix));

        // Detecting payload from the corrupted matrix should throw an exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    private static class ModuleMatrix {
        private static final int MATRIX_SIZE = 21;
        private static final byte FINDER_PATTERN_SIZE = 7;
        private static final byte QUIET_ZONE_SIZE = 1;

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReservedCell(row, col)) {
                        cells.add(new int[]{row, col});
                    }
                }
            }
            return cells;
        }

        private boolean isReservedCell(int row, int col) {
            // Check if the cell is part of any reserved area
            for (int rOffset = 0; rOffset <= MATRIX_SIZE - FINDER_PATTERN_SIZE -QUIET_ZONE_SIZE; rOffset++) {
                for (int cOffset = 0; cOffset <= MATRIX_SIZE - FINDER_PATTERN_SIZE -QUIET_ZONE_SIZE; cOffset++) {
                    if (((rOffset == 0 && cOffset == 0) ||
                         (rOffset == 0 && cOffset == MATRIX_SIZE - FINDER_PATTERN_SIZE -QUIET_ZONE_SIZE) ||
                         (rOffset == MATRIX_SIZE - FINDER_PATTERN_SIZE -QUIET_ZONE_SIZE && cOffset == 0))
                        && col >= cOffset && col < cOffset + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE &&
                           row >= rOffset && row < rOffset + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE) {
                        return true;
                    }
                }
            }
            return false;
        }
    }
}