import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main() runs without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        // Assert that the ASCII rendering is correct in terms of size and content
        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 lines");
        assertTrue(ascii.matches("[.#]+(\\n[.#]+)*"), "ASCII rendering should only contain '#' and '.'");

        assertTrue(isValid, "Matrix should be valid after encoding and placing finders");
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        int[] dataCell = dataOrder.get(0); // First data cell
        matrix[dataCell[0]][dataCell[1]] = !matrix[dataCell[0]][dataCell[1]];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after corrupting a data cell");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Decoding an invalid matrix should throw IllegalArgumentException with message 'Invalid matrix'");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter one cell of the top-left finder pattern
        int row = 0;
        int col = 0;
        matrix[row][col] = !matrix[row][col];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after corrupting a finder pattern");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Decoding an invalid matrix should throw IllegalArgumentException with message 'Invalid matrix'");
    }
}