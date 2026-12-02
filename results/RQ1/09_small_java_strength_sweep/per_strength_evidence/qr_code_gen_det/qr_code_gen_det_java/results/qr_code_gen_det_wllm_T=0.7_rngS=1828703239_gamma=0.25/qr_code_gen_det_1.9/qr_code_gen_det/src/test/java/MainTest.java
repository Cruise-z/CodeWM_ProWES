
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
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding and decoding");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Check the size of the ASCII representation
        String[] lines = ascii.split("\n");
        assertEquals(ModuleMatrix.SIZE, lines.length, "ASCII representation should have 21 lines");

        for (String line : lines) {
            assertEquals(ModuleMatrix.SIZE, line.length(), "Each line should have 21 characters");
        }

        // Check that the ASCII representation only contains '#' and '.'
        for (char c : ascii.toCharArray()) {
            assertTrue(c == '#' || c == '.' || c == '\n', "ASCII representation should only contain '#' and '.'");
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        for (int y = 0; y < ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < ModuleMatrix.SIZE; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix), "Matrix should be invalid after data corruption");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw IllegalArgumentException for corrupted matrix");
                    // Revert the bit flip for further tests
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                for (int dy = 0; dy < 7; dy++) {
                    for (int dx = 0; dx < 7; dx++) {
                        matrix[y + dy][x + dx] = !matrix[y + dy][x + dx];
                        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder corruption");
                        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw IllegalArgumentException for corrupted matrix");
                        // Revert the bit flip for further tests
                        matrix[y + dy][x + dx] = !matrix[y + dy][x + dx];
                    }
                }
            }
        }

        // Also test the bottom-left finder pattern
        for (int dy = 0; dy < 7; dy++) {
            for (int dx = 0; dx < 7; dx++) {
                matrix[14 + dy][0 + dx] = !matrix[14 + dy][0 + dx];
                assertFalse(Main.validate(matrix), "Matrix should be invalid after finder corruption");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw IllegalArgumentException for corrupted matrix");
                // Revert the bit flip for further tests
                matrix[14 + dy][0 + dx] = !matrix[14 + dy][0 + dx];
            }
        }
    }

    private boolean isReservedCell(int y, int x) {
        // Check if the cell is part of a finder pattern or quiet zone
        for (int py : new int[]{0, 14}) {
            for (int px : new int[]{0, 14}) {
                if (Math.abs(y - py) <= 1 && Math.abs(x - px) <= 1) {
                    return true;
                }
            }
        }
        return Math.abs(y - 14) <= 1 && Math.abs(x - 0) <= 1;
    }
}