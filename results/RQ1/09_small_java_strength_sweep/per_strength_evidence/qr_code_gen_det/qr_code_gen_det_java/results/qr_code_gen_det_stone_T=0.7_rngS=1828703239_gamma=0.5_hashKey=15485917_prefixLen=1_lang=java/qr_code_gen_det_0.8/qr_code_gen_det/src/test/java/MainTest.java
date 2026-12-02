import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main completes without throwing exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Check dimensions
        assertEquals(21, matrix.length);
        for (int i = 0; i < matrix.length; i++) {
            assertEquals(21, matrix[i].length);
        }

        // Check ASCII rendering dimensions and characters
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.');
            }
        }

        // Check validation
        assertTrue(Main.validate(matrix));

        // Check detection
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Revert the change
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter one finder pattern cell
        FinderPattern pattern = new FinderPattern();
        boolean[][] template = pattern.TEMPLATE;

        // Top-left finder pattern
        for (int i = 0; i < template.length; i++) {
            for (int j = 0; j < template[i].length; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Revert the change
                matrix[i][j] = !matrix[i][j];
            }
        }

        // Top-right finder pattern
        int size = matrix.length;
        for (int i = 0; i < template.length; i++) {
            for (int j = 0; j < template[i].length; j++) {
                matrix[i][size - 7 + j] = !matrix[i][size - 7 + j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Revert the change
                matrix[i][size - 7 + j] = !matrix[i][size - 7 + j];
            }
        }

        // Bottom-left finder pattern
        for (int i = 0; i < template.length; i++) {
            for (int j = 0; j < template[i].length; j++) {
                matrix[size - 7 + i][j] = !matrix[size - 7 + i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Revert the change
                matrix[size - 7 + i][j] = !matrix[size - 7 + i][j];
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 7 && col < 7) ||
               (row < 7 && col >= 14) ||
               (row >= 14 && col < 7);
    }
}