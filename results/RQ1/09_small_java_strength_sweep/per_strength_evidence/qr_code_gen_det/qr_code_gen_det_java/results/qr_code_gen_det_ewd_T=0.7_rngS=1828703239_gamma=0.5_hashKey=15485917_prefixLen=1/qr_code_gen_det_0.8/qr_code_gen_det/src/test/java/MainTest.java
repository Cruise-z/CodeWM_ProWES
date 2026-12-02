import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(isValid, "Matrix should be valid after encoding.");
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload.");

        // Verify ASCII rendering
        String expectedAscii = "..######...............\n" +
                               "..#....#...............\n" +
                               "..#.#..#...............\n" +
                               "..#....#...............\n" +
                               "..######...............\n" +
                               "........................\n" +
                               "........................\n" +
                               "........................\n" +
                               "........................\n" +
                               "........................\n" +
                               "........................\n" +
                               "........................\n" +
                               "........................\n" +
                               ".....#####.............\n" +
                               ".....#...#.............\n" +
                               ".....#.#.#.............\n" +
                               ".....#...#.............\n" +
                               ".....#####.............\n" +
                               "........................\n" +
                               "........................\n" +
                               "........................\n" +
                               "........................\n";
        assertEquals(expectedAscii, asciiRender, "ASCII rendering does not match expected output.");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit (not in reserved cells)
        for (int row = 0; row < 21; row++) {
            for (int col = 0; col < 21; col++) {
                if (!isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix should be invalid after data cell corruption.");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception should have a message.");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder pattern corruption.");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception should have a message.");
    }

    private boolean isReserved(int row, int col) {
        int[][] FINDER_PATTERN_POSITIONS = {{0, 0}, {0, 14}, {14, 0}};
        for (int[] pos : FINDER_PATTERN_POSITIONS) {
            if (Math.abs(pos[0] - row) <= 7 && Math.abs(pos[1] - col) <= 7) {
                return true;
            }
        }
        return false;
    }
}