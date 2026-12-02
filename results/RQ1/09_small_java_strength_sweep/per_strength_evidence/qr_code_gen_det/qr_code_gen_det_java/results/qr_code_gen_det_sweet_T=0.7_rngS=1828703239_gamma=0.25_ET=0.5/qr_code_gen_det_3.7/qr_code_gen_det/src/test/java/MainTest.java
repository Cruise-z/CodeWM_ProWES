
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without exceptions
        Main.main(new String[]{"test"});
    }

    @Test
    public void testRoundTripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedAscii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        // Check ASCII rendering dimensions and characters
        String[] lines = renderedAscii.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.');
            }
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random data bit in the matrix
        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[y].length; x++) {
                if (!isFinderOrQuietZone(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        for (int y = 0; y < Main.FinderPattern.FINDER_SIZE; y++) {
            for (int x = 0; x < Main.FinderPattern.FINDER_SIZE; x++) {
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit
                matrix[y][x] = !matrix[y][x];
            }
        }

        // Alter a cell in the top-right finder pattern
        for (int y = 0; y < Main.FinderPattern.FINDER_SIZE; y++) {
            for (int x = Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE; x < Main.ModuleMatrix.SIZE; x++) {
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit
                matrix[y][x] = !matrix[y][x];
            }
        }

        // Alter a cell in the bottom-left finder pattern
        for (int y = Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE; y < Main.ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < Main.FinderPattern.FINDER_SIZE; x++) {
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit
                matrix[y][x] = !matrix[y][x];
            }
        }
    }

    private boolean isFinderOrQuietZone(int x, int y) {
        return (x < Main.FinderPattern.FINDER_SIZE + Main.FinderPattern.QUIET_ZONE_SIZE &&
                y < Main.FinderPattern.FINDER_SIZE + Main.FinderPattern.QUIET_ZONE_SIZE) || // Top-left
               (x < Main.FinderPattern.FINDER_SIZE + Main.FinderPattern.QUIET_ZONE_SIZE &&
                y > Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - Main.FinderPattern.QUIET_ZONE_SIZE) || // Bottom-left
               (x > Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - Main.FinderPattern.QUIET_ZONE_SIZE &&
                y < Main.FinderPattern.FINDER_SIZE + Main.FinderPattern.QUIET_ZONE_SIZE); // Top-right
    }
}