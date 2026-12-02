import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding.");
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload.");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        assertNotNull(asciiRender, "ASCII rendering should not be null.");
        assertEquals(21, asciiRender.split("\n").length, "ASCII rendering should have 21 lines.");
        for (String line : asciiRender.split("\n")) {
            assertEquals(21, line.length(), "Each line in ASCII rendering should have 21 characters.");
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        for (int row = 0; row < 21; row++) {
            for (int col = 0; col < 21; col++) {
                if (!ModuleMatrix.isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    assertFalse(Main.validate(matrix), "Matrix should be invalid after data corruption.");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                            "Detecting payload from a corrupted matrix should throw an exception.");
                    // Flip the bit back to restore the original state
                    matrix[row][col] = !matrix[row][col];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        FinderPattern finderPattern = new FinderPattern();
        for (int pos : ModuleMatrix.FINDER_PATTERN_POSITIONS) {
            for (int i = 0; i < FinderPattern.SIZE; i++) {
                for (int j = 0; j < FinderPattern.SIZE; j++) {
                    matrix[pos + i][pos + j] = !matrix[pos + i][pos + j];
                    assertFalse(Main.validate(matrix), "Matrix should be invalid after altering a finder pattern.");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                            "Detecting payload from a matrix with altered finder pattern should throw an exception.");
                    // Restore the original state
                    matrix[pos + i][pos + j] = !matrix[pos + i][pos + j];
                }
            }
        }

        // Bottom-left corner
        int blRow = ModuleMatrix.FINDER_PATTERN_POSITIONS[1];
        int blCol = ModuleMatrix.FINDER_PATTERN_POSITIONS[0];
        for (int i = 0; i < FinderPattern.SIZE; i++) {
            for (int j = 0; j < FinderPattern.SIZE; j++) {
                matrix[blRow + i][blCol + j] = !matrix[blRow + i][blCol + j];
                assertFalse(Main.validate(matrix), "Matrix should be invalid after altering a finder pattern.");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                        "Detecting payload from a matrix with altered finder pattern should throw an exception.");
                // Restore the original state
                matrix[blRow + i][blCol + j] = !matrix[blRow + i][blCol + j];
            }
        }
    }

    // Helper class to access the private method isReserved from ModuleMatrix
    private static class ModuleMatrix {
        private static final int[] FINDER_PATTERN_POSITIONS = {0, 14};

        private static boolean isReserved(int row, int col) {
            for (int pos : FINDER_PATTERN_POSITIONS) {
                if (Math.abs(pos - row) <= 7 && Math.abs(pos - col) <= 7) {
                    return true;
                }
            }
            // Bottom-left corner
            if (Math.abs(FINDER_PATTERN_POSITIONS[1] - row) <= 7 && Math.abs(FINDER_PATTERN_POSITIONS[0] - col) <= 7) {
                return true;
            }
            return false;
        }
    }

    // Helper class to access the constant SIZE from FinderPattern
    private static class FinderPattern {
        private static final int SIZE = 7;
    }
}