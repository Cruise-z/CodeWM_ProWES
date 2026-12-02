import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test ensures that the main method runs without throwing exceptions
        Main.main(new String[]{});
        // Since the main method does not have side effects or print statements, we just call it.
    }

    @Test
    public void testRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(isValid);
        assertEquals(payload, detectedPayload);
        assertFalse(asciiRender.isEmpty());
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!ModuleMatrix.isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    matrix[i][j] = !matrix[i][j]; // Flip back to original
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        FinderPattern fp = new FinderPattern();
        int[] finderPositions = {0, 14};
        for (int pos : finderPositions) {
            for (int i = 0; i < FinderPattern.SIZE; i++) {
                for (int j = 0; j < FinderPattern.SIZE; j++) {
                    if (fp.validate(matrix, pos, pos)) {
                        matrix[pos + i][pos + j] = !matrix[pos + i][pos + j];
                        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                        matrix[pos + i][pos + j] = !matrix[pos + i][pos + j]; // Flip back to original
                    }
                }
            }
        }
    }
}