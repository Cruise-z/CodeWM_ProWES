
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
    public void testDataCellCorruptionRejection() {
        String payload = "DATA";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int bitCount = matrix.length * matrix[0].length - 57; // Total bits minus finder and quiet zone bits
        boolean[] bits = Main.ModuleMatrix.readBits(matrix, bitCount);

        // Flip one bit
        int flipIndex = bitCount - 1; // Flip the last bit of the payload
        bits[flipIndex] = !bits[flipIndex];
        Main.ModuleMatrix.writeBits(matrix, bits);

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the top-left finder pattern
        int finderRow = 3;
        int finderCol = 3;
        matrix[finderRow][finderCol] = !matrix[finderRow][finderCol];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}