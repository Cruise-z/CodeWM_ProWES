import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main completes without exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testAsciiRendering() {
        String payload = "ASCII";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length);
        assertEquals(421, ascii.length()); // 21 lines * 20 chars + 20 newlines
    }

    @Test
    public void testDataCellCorruption() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int bitIndex = 5; // Index to corrupt
        List<int[]> order = new ModuleMatrix().dataCellsOrder(21);
        int[] pos = order.get(bitIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]]; // Flip the bit

        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertFalse(Main.validate(matrix));
    }

    @Test
    public void testFinderPatternCorruption() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int finderRow = 3;
        int finderCol = 3;
        matrix[finderRow][finderCol] = !matrix[finderRow][finderCol]; // Flip the corner of the top-left finder pattern

        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertFalse(Main.validate(matrix));
    }
}