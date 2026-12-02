
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and ensure it returns without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        // Encode a payload and immediately decode it to ensure correctness
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        // Verify validation passes
        assertTrue(Main.validate(matrix));

        // Verify ASCII rendering dimensions and characters
        String ascii = Main.renderAscii(matrix);
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        // Encode a payload
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one non-reserved data bit
        for (int y = 0; y < Main.ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.SIZE; x++) {
                if (!isReserved(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    // Verify validation fails after corruption
                    assertFalse(Main.validate(matrix));
                    // Verify decode throws an exception after corruption
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit to its original state
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        // Encode a payload
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        Main.FinderPattern fp = new Main.FinderPattern();
        for (int y = 0; y < Main.ModuleMatrix.FINDER_SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.FINDER_SIZE; x++) {
                // Top-left finder pattern
                matrix[y][x] = !matrix[y][x];
                // Verify validation fails after corruption
                assertFalse(Main.validate(matrix));
                // Verify decode throws an exception after corruption
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit to its original state
                matrix[y][x] = !matrix[y][x];

                // Top-right finder pattern
                matrix[y][Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - y] = !matrix[y][Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - y];
                // Verify validation fails after corruption
                assertFalse(Main.validate(matrix));
                // Verify decode throws an exception after corruption
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit to its original state
                matrix[y][Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - y] = !matrix[y][Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - y];

                // Bottom-left finder pattern
                matrix[Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - y][x] = !matrix[Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - y][x];
                // Verify validation fails after corruption
                assertFalse(Main.validate(matrix));
                // Verify decode throws an exception after corruption
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit to its original state
                matrix[Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - y][x] = !matrix[Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - y][x];
            }
        }
    }

    private boolean isReserved(int row, int col) {
        return (row < Main.ModuleMatrix.FINDER_SIZE + Main.ModuleMatrix.QUIET_ZONE_SIZE && col < Main.ModuleMatrix.FINDER_SIZE + Main.ModuleMatrix.QUIET_ZONE_SIZE)
                || (row < Main.ModuleMatrix.FINDER_SIZE + Main.ModuleMatrix.QUIET_ZONE_SIZE && col >= Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE)
                || (row >= Main.ModuleMatrix.SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE && col < Main.ModuleMatrix.FINDER_SIZE + Main.ModuleMatrix.QUIET_ZONE_SIZE);
    }
}