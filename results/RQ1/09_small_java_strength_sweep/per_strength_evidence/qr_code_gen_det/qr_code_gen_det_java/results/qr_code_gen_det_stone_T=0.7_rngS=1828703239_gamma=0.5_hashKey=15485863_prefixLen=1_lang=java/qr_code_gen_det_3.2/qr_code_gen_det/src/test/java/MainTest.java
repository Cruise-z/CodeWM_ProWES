import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test simply calls Main.main to ensure it runs without exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(originalPayload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testValidateCorruptedDataBit() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Flip a random non-reserved data bit
        int[] dataCell = getFirstNonReservedDataCell(matrix);
        matrix[dataCell[0]][dataCell[1]] = !matrix[dataCell[0]][dataCell[1]];

        assertFalse(Main.validate(matrix), "Validation should fail with a corrupted data bit");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testValidateCorruptedFinderPattern() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Alter a cell in the top-left finder pattern
        int row = 0;
        int col = 0;
        matrix[row][col] = !matrix[row][col];

        assertFalse(Main.validate(matrix), "Validation should fail with a corrupted finder pattern");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage());
    }

    private int[] getFirstNonReservedDataCell(boolean[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (!isReserved(row, col)) {
                    return new int[]{row, col};
                }
            }
        }
        throw new IllegalStateException("No non-reserved data cell found");
    }

    private boolean isReserved(int row, int col) {
        int[][] finderPositions = {{0, 0}, {0, 14}, {14, 0}};
        for (int[] pos : finderPositions) {
            FinderPattern fp = new Main.FinderPattern();
            if (fp.validateSquare(pos[0], pos[1], row, col) || fp.isQuietZone(pos[0], pos[1], row, col)) {
                return true;
            }
        }
        return false;
    }
}