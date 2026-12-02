import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String rendered = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit (ensure it's not a reserved cell)
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!isReserved(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Flip it back to restore original state
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a finder pattern
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j]; // Top-left
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Flip it back to restore original state
                matrix[i][j] = !matrix[i][j];

                matrix[i][21 - 7 + j] = !matrix[i][21 - 7 + j]; // Top-right
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Flip it back to restore original state
                matrix[i][21 - 7 + j] = !matrix[i][21 - 7 + j];

                matrix[21 - 7 + i][j] = !matrix[21 - 7 + i][j]; // Bottom-left
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Flip it back to restore original state
                matrix[21 - 7 + i][j] = !matrix[21 - 7 + i][j];
            }
        }
    }

    private boolean isReserved(int row, int col) {
        int size = 21;
        if (row < 7 && col < 7) return true; // top-left
        if (row < 7 && col > size - 8) return true; // top-right
        if (row > size - 8 && col < 7) return true; // bottom-left
        if ((row >= 8 && row <= 12 && col == 6) || (row == 6 && col >= 8 && col <= 12) ||
            (row >= 8 && row <= 12 && col == size - 7) || (row == 6 && col >= size - 12 && col <= size - 8) ||
            (row >= size - 7 && row <= size - 3 && col == 6) || (row == size - 6 && col >= 8 && col <= 12)) return true;
        return false;
    }
}