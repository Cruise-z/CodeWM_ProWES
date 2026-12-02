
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
    public void testAsciiRendering() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, ascii.split("\n").length); // Ensure 21 lines
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length()); // Ensure each line is 21 characters long
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int bitCount = Main.SIZE * Main.SIZE - new Main.ModuleMatrix().dataCellsOrder(Main.SIZE).size();

        // Flip one data bit
        boolean[] bits = new Main.ModuleMatrix().readBits(matrix, bitCount - 1);
        bits[0] = !bits[0];
        new Main.ModuleMatrix().writeBits(matrix, bits);

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("FINDER");

        // Corrupt the top-left finder pattern
        for (int i = 0; i < Main.FinderPattern.SIZE; i++) {
            for (int j = 0; j < Main.FinderPattern.SIZE; j++) {
                matrix[i][j] = !matrix[i][j];
            }
        }

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}