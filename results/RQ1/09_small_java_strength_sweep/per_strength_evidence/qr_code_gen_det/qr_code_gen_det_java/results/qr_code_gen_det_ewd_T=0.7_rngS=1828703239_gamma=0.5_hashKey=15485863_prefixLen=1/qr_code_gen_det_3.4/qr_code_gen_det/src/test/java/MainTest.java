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
        assertEquals("#####....######.....##\n" +
                     "#...#.##...........\n" +
                     "###..#.#...........\n" +
                     "#####.#............\n" +
                     ".....##............\n" +
                     ".....##............\n" +
                     ".....##............\n" +
                     "...................\n" +
                     ".....##............\n" +
                     ".....##............\n" +
                     ".....##............\n" +
                     "#################\n" +
                     "#...............#\n" +
                     "#...#####.......\n" +
                     "#...#####.......\n" +
                     "#...#####.......\n" +
                     "#...............#\n" +
                     "#################\n" +
                     ".....##............\n" +
                     ".....##............\n" +
                     ".....##............\n" +
                     ".....##............", Main.renderAscii(matrix));
    }

    @Test
    public void testDataBitFlippingCorruption() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Flip a data bit (not reserved)
        int dataBitPosition = 0;
        List<int[]> dataCellOrder = ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        int[] dataCell = dataCellOrder.get(dataBitPosition);
        matrix[dataCell[0]][dataCell[1]] = !matrix[dataCell[0]][dataCell[1]];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternAlterationCorruption() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Alter a finder pattern cell
        int row = 0, col = 0;  // Top-Left
        int offsetRow = 0, offsetCol = 0;  // Altering the top-left cell of the finder pattern
        matrix[row + offsetRow][col + offsetCol] = !matrix[row + offsetRow][col + offsetCol];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}