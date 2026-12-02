
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and ensure it completes successfully without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertFalse(ascii.isEmpty());
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        for (int y = 0; y < Main.ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.SIZE; x++) {
                if (!isInReservedArea(x, y)) {
                    matrix[x][y] = !matrix[x][y];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit
                    matrix[x][y] = !matrix[x][y];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        for (int posx : new int[]{0, Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE, Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE}) {
            for (int posy : new int[]{0, Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE, Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE}) {
                // Flip a cell within the finder pattern
                for (int dx = 0; dx < Main.FinderPattern.FINDER_SIZE; dx++) {
                    for (int dy = 0; dy < Main.FinderPattern.FINDER_SIZE; dy++) {
                        int x = posx + dx;
                        int y = posy + dy;
                        if (x < Main.ModuleMatrix.SIZE && y < Main.ModuleMatrix.SIZE) {
                            matrix[x][y] = !matrix[x][y];
                            assertFalse(Main.validate(matrix));
                            assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                            // Restore the bit
                            matrix[x][y] = !matrix[x][y];
                        }
                    }
                }
            }
        }
    }

    private boolean isInReservedArea(int x, int y) {
        for (int posx : new int[]{0, Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE, Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE}) {
            for (int posy : new int[]{0, Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE, Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE}) {
                if (Math.abs(x - posx) < Main.FinderPattern.FINDER_SIZE + Main.ModuleMatrix.QUIET_ZONE && Math.abs(y - posy) < Main.FinderPattern.FINDER_SIZE + Main.ModuleMatrix.QUIET_ZONE) {
                    return true;
                }
            }
        }
        return false;
    }
}