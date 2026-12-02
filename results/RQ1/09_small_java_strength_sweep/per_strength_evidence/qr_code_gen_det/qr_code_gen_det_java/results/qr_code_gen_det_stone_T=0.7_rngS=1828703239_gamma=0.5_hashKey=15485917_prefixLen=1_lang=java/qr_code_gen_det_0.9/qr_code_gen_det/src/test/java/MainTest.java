import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(valid);
        assertEquals(payload, detectedPayload);
        assertEquals(21 * 21, ascii.chars().filter(ch -> ch == '\n').count() + 1); // 21 lines
        ascii.lines().forEach(line -> assertEquals(21, line.length())); // Each line has 21 characters
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        int size = matrix.length;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!ModuleMatrix.isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    matrix[i][j] = !matrix[i][j]; // Revert the change
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        FinderPattern pattern = new FinderPattern();
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !pattern.TEMPLATE[i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                matrix[i][j] = pattern.TEMPLATE[i][j]; // Revert the change
            }
        }
    }
}

class ModuleMatrix {
    private static boolean isReservedCell(int row, int col) {
        return (row < 7 && col < 7) ||
               (row < 7 && col >= 14) ||
               (row >= 14 && col < 7);
    }
}

class FinderPattern {
    static final boolean[][] TEMPLATE = {
        {true, true, true, true, true, true, true},
        {true, false, false, false, false, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, false, false, false, false, true},
        {true, true, true, true, true, true, true}
    };
}