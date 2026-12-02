import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String rendered = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detected = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        assertTrue(valid);
        assertEquals(fixture, detected);
        assertFalse(rendered.isEmpty());
    }

    @Test
    public void testDataCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Flip a non-reserved data bit
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!ModuleMatrix.isReservedCell(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    boolean valid = Main.validate(matrix);
                    Exception exception = null;
                    try {
                        Main.detectPayload(matrix);
                    } catch (Exception e) {
                        exception = e;
                    }
                    assertFalse(valid);
                    assertNotNull(exception);
                    assertEquals(IllegalArgumentException.class, exception.getClass());
                    // Restore the bit for further tests
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Alter a cell in the top-left finder pattern
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                if (ModuleMatrix.isReservedCell(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    boolean valid = Main.validate(matrix);
                    Exception exception = null;
                    try {
                        Main.detectPayload(matrix);
                    } catch (Exception e) {
                        exception = e;
                    }
                    assertFalse(valid);
                    assertNotNull(exception);
                    assertEquals(IllegalArgumentException.class, exception.getClass());
                    // Restore the bit for further tests
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }
}