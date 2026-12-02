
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
        assertTrue(Main.validate(matrix));

        // Flip one data bit
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Flip the bit back for other tests
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        assertTrue(Main.validate(matrix));

        // Corrupt the top-left finder pattern
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Flip the bit back for other tests
                matrix[i][j] = !matrix[i][j];
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 7 && col < 7) || // Top-left
               (row < 7 && col >= 14) || // Top-right
               (row >= 14 && col < 7); // Bottom-left
    }
}