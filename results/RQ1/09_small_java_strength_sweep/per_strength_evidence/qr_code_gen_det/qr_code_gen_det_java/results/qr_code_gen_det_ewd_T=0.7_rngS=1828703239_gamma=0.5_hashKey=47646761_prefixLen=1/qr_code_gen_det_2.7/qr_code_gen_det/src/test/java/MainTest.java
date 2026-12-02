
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
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int bitCount = Main.ModuleMatrix.dataCellsOrder(Main.ModuleMatrix.SIZE).size();
        boolean[] bits = Main.ModuleMatrix.readBits(matrix, bitCount);

        // Flip one data bit
        for (int i = 0; i < bits.length; i++) {
            bits[i] = !bits[i];
            Main.ModuleMatrix.writeBits(matrix, bits);
            assertFalse(Main.validate(matrix));
            assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
            // Revert the flip for next iteration
            bits[i] = !bits[i];
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a finder pattern
        for (int i = 0; i < Main.ModuleMatrix.FINDERS_COUNT; i++) {
            int x = (i == 1) ? Main.ModuleMatrix.SIZE - 8 : 0;
            int y = (i == 2) ? Main.ModuleMatrix.SIZE - 8 : 0;

            // Flip one bit in the finder pattern
            for (int row = y; row < y + Main.FinderPattern.TEMPLATE.length; row++) {
                for (int col = x; col < x + Main.FinderPattern.TEMPLATE[row - y].length; col++) {
                    matrix[row][col] = !matrix[row][col];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Revert the flip for next iteration
                    matrix[row][col] = !matrix[row][col];
                }
            }
        }
    }
}