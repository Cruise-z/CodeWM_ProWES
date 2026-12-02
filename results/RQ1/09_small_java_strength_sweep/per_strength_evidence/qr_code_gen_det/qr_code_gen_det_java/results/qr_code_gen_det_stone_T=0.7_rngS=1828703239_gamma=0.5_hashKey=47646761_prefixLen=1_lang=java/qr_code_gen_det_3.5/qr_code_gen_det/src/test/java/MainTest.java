import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main does not throw any exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int dataSize = 21 * 21;

        // Flip one data bit
        ModuleMatrix matrixModule = new ModuleMatrix();
        List<int[]> dataCells = matrixModule.dataCellsOrder(ModuleMatrix.SIZE);
        int bitIndex = 5; // Arbitrary index to corrupt a data bit
        int[] pos = dataCells.get(bitIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a cell in the top-left finder pattern
        int topLeftRow = 3;
        int topLeftCol = 3;
        matrix[topLeftRow][topLeftCol] = !matrix[topLeftRow][topLeftCol];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 lines");

        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length(), "Each ASCII line should have 21 characters");

            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "ASCII characters should be '#' or '.'");
            }
        }
    }
}