import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main() runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String rendered = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
        
        // Check the size of the rendered ASCII string
        assertEquals(21 * 22, rendered.length(), "Rendered ASCII string should have 21 lines with newline characters");

        // Example of checking a known character in the rendered ASCII
        assertEquals('#', rendered.charAt(0), "Top-left corner of the matrix should be a finder pattern, hence '#'");
    }

    @Test
    public void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Corrupt a data cell by flipping a bit
        for (int row = 0; row < 21; row++) {
            for (int col = 0; col < 21; col++) {
                if (!ModuleMatrix.isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    assertFalse(Main.validate(matrix), "Matrix with corrupted data cell should fail validation");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding corrupted matrix should throw IllegalArgumentException");
                    // Restore the cell to continue testing other cells
                    matrix[row][col] = !matrix[row][col];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Corrupt the top-left finder pattern by flipping a bit
        FinderPattern fp = new FinderPattern();
        List<int[]> quietZoneCells = fp.quietZoneCells(0, 0);
        List<int[]> patternCells = fp.quietZoneCells(0, 0);
        patternCells.addAll(fp.quietZoneCells(0, 0));
        
        for (int[] cell : patternCells) {
            int row = cell[0];
            int col = cell[1];
            if (row >= 0 && row < 21 && col >= 0 && col < 21) {
                matrix[row][col] = !matrix[row][col];
                assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should fail validation");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding corrupted matrix should throw IllegalArgumentException");
                // Restore the cell to continue testing other cells
                matrix[row][col] = !matrix[row][col];
            }
        }
    }
}