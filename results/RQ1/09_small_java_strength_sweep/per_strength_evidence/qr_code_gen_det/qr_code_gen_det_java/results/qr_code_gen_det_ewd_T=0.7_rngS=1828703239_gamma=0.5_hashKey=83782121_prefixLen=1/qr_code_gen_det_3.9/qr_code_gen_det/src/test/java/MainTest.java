import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMain_SmokeRun_ReturnsNormally() {
        Main.main(new String[]{});
    }

    @Test
    void testRoundTrip_EncoderDecoder_ReturnOriginalPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
    }

    @Test
    void testAsciiRendering_Stability_SizeAndCharacters() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiOutput = Main.renderAscii(matrix);
        String[] lines = asciiOutput.split("\n");

        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.');
            }
        }
    }

    @Test
    void testCorruption_RejectDataBitFlip_ThrowsExceptionOnDetect() {
        String payload = "CHECK";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        flipBit(matrix);
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    void testCorruption_RejectFinderAlteration_ThrowsExceptionOnDetect() {
        String payload = "ALTER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        alterFinder(matrix);
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    private void flipBit(boolean[][] matrix) {
        final int MATRIX_SIZE = 21;
        final int DATA_CELL_INDEX = 100;  // Arbitrarily picked data cell index, not in reserved area

        List<int[]> order = ModuleMatrix.dataCellsOrder(MATRIX_SIZE);
        if (DATA_CELL_INDEX < 0 || DATA_CELL_INDEX >= order.size()) {
            throw new IllegalArgumentException("Invalid data cell index");
        }

        int[] pos = order.get(DATA_CELL_INDEX);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];  // Flip bit at selected data cell
    }

    private void alterFinder(boolean[][] matrix) {
        final int FINDER_ROW = 0;
        final int FINDER_COL = 0;
        final boolean[][] TEMPLATE = {
            {true, true, true, true, true, true, true},
            {true, false, false, false, false, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, false, false, false, false, true},
            {true, true, true, true, true, true, true}
        };

        matrix[FINDER_ROW][FINDER_COL] = !TEMPLATE[FINDER_ROW][FINDER_COL];  // Alter top-left finder template bit at (0, 0)
    }
}