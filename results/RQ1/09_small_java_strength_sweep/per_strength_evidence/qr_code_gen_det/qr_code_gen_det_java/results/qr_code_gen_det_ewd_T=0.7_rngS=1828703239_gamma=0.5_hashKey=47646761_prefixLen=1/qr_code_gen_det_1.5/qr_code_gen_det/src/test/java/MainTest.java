import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main() runs without throwing any exceptions.
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(21, asciiRendering.split("\n").length);
        for (String line : asciiRendering.split("\n")) {
            assertEquals(21, line.length());
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.');
            }
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "DATA";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int dataSize = payload.getBytes().length + 2; // Length byte + payload + checksum byte
        List<int[]> dataCells = Main.ModuleMatrix.dataCellsOrder(matrix.length);
        int bitIndex = dataSize * 8 - 1; // Flip the last bit of the payload
        int[] cell = dataCells.get(bitIndex / 8);
        int bitOffset = bitIndex % 8;
        matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Flip the bit

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("FINDER");

        // Corrupt the top-left finder pattern
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                matrix[i][j] = !matrix[i][j]; // Restore the cell
            }
        }

        // Corrupt the top-right finder pattern
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][matrix.length - 7 + j] = !matrix[i][matrix.length - 7 + j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                matrix[i][matrix.length - 7 + j] = !matrix[i][matrix.length - 7 + j]; // Restore the cell
            }
        }

        // Corrupt the bottom-left finder pattern
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[matrix.length - 7 + i][j] = !matrix[matrix.length - 7 + i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                matrix[matrix.length - 7 + i][j] = !matrix[matrix.length - 7 + i][j]; // Restore the cell
            }
        }
    }
}