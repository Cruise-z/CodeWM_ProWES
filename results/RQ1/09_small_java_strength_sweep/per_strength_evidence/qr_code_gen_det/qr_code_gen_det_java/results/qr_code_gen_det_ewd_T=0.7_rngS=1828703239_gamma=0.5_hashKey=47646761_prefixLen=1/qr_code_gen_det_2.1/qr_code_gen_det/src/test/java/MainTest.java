
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main does not throw any exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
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
            assertEquals(21, line.length()); // Ensure each line is 21 characters
        }
    }

    @Test
    public void testDataCellCorruption() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int bitCount = Main.encodeToMatrix("").length * Main.encodeToMatrix("").length - new Validator().getReservedCellCount();
        boolean[] bits = new ModuleMatrix().readBits(matrix, bitCount);

        // Flip one bit
        int flipIndex = bits.length / 2; // Flip the middle bit
        bits[flipIndex] = !bits[flipIndex];
        new ModuleMatrix().writeBits(matrix, bits);

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruption() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        new FinderPattern().apply(matrix, 0, 0); // Corrupt the top-left finder pattern

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}