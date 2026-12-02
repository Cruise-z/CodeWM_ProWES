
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
        int bitCount = Main.SIZE * Main.SIZE - Main.FinderPattern.SIZE * Main.FinderPattern.SIZE * 3 - 3 * 9;
        boolean[] bits = Main.matrixModule.readBits(matrix, bitCount);

        // Flip one data bit
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bits[i] = false;
            } else {
                bits[i] = true;
            }
            Main.matrixModule.writeBits(matrix, bits);
            assertFalse(Main.validate(matrix));
            try {
                Main.detectPayload(matrix);
                fail("Expected IllegalArgumentException due to data corruption");
            } catch (IllegalArgumentException e) {
                // Expected exception
            }
            // Flip the bit back to original
            bits[i] = !bits[i];
            Main.matrixModule.writeBits(matrix, bits);
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the top-left finder pattern
        for (int i = 0; i < Main.FinderPattern.SIZE; i++) {
            for (int j = 0; j < Main.FinderPattern.SIZE; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix));
                try {
                    Main.detectPayload(matrix);
                    fail("Expected IllegalArgumentException due to finder pattern corruption");
                } catch (IllegalArgumentException e) {
                    // Expected exception
                }
                // Flip the cell back to original
                matrix[i][j] = !matrix[i][j];
            }
        }
    }
}