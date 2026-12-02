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
        String asciiRendering = Main.renderAscii(matrix);

        assertTrue(Main.validate(matrix), "Matrix validation failed");
        assertEquals(originalPayload, Main.detectPayload(matrix), "Detected payload mismatch");

        // Example of ASCII rendering check
        String[] asciiLines = asciiRendering.split("\n");
        assertEquals(21, asciiLines.length, "Rendered ASCII should be 21 lines");
        for (String line : asciiLines) {
            assertEquals(21, line.length(), "Each ASCII line should be 21 characters long");
            assertTrue(line.matches("[.#]+"), "Each character in the ASCII rendering should be '#' or '.'");
        }
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupt one data bit
        List<int[]> dataCells = ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        int[] corruptCell = dataCells.get(0); // Choose the first data cell
        matrix[corruptCell[0]][corruptCell[1]] = !matrix[corruptCell[0]][corruptCell[1]];

        assertFalse(Main.validate(matrix), "Validation should fail with corrupted data bit");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupt one cell of the top-left finder pattern
        int row = 0, col = 0;
        matrix[row][col] = !matrix[row][col];

        assertFalse(Main.validate(matrix), "Validation should fail with corrupted finder pattern");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage());
    }
}