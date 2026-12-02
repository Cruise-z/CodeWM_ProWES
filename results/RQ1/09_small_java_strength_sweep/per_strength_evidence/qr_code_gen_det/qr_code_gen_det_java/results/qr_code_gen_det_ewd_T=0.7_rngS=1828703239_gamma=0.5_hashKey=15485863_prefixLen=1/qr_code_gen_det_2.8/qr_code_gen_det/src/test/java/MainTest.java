import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test simply calls Main.main and ensures it doesn't throw exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        assertTrue(Main.validate(matrix));
        assertEquals(originalPayload, Main.detectPayload(matrix));
        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Flip a single data cell
        List<int[]> dataCells = ModuleMatrix.dataCellsOrder(matrix.length);
        int[] cellToFlip = dataCells.get(1); // Choose an arbitrary data cell
        matrix[cellToFlip[0]][cellToFlip[1]] = !matrix[cellToFlip[0]][cellToFlip[1]];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Matrix validation failed", exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Alter a cell in the top-left finder pattern
        int row = 0, col = 0;
        matrix[row][col] = !matrix[row][col];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Matrix validation failed", exception.getMessage());
    }

    // Nested class to access package-private methods in Main
    private static class ModuleMatrix {
        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReserved(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        private static boolean isReserved(int r, int c) {
            int size = 7 + 2 * 2;  // Finder size + quiet zone
            return (r < size && c < size) ||  // Top-left
                   (r < size && c > r - size && c < size - 7 + r) ||  // Top-right
                   (r > r - size && c < size - 7 + r);  // Bottom-left
        }
    }
}