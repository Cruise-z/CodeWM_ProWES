import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix), "Matrix validation failed");
        assertEquals(payload, Main.detectPayload(matrix), "Detected payload does not match the original");

        // Verify ASCII rendering size and characters
        String[] lines = asciiRendering.split("\n");
        assertEquals(Main.MATRIX_SIZE, lines.length, "Incorrect number of lines in ASCII rendering");
        for (String line : lines) {
            assertEquals(Main.MATRIX_SIZE, line.length(), "Incorrect line length in ASCII rendering");
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Invalid character in ASCII rendering");
            }
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Initial matrix validation failed");

        // Flip a non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(Main.MATRIX_SIZE);
        for (int[] cell : dataCells) {
            if (!moduleMatrix.isReserved(cell[0], cell[1])) {
                matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];
                break;
            }
        }

        assertFalse(Main.validate(matrix), "Corrupted matrix should not be valid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Expected exception message mismatch");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Initial matrix validation failed");

        // Alter a finder pattern cell
        FinderPattern fp = new FinderPattern();
        int row = 0;
        int col = 0;
        for (int r = 0; r < Main.FINDER_PATTERN_SIZE; r++) {
            for (int c = 0; c < Main.FINDER_PATTERN_SIZE; c++) {
                if (fp.PATTERN[r][c] == 1) {
                    matrix[row + r][col + c] = false;
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Corrupted matrix should not be valid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Expected exception message mismatch");
    }
}