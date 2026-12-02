import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);
        String asciiRender = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        assertNotNull(asciiRender);
        assertTrue(valid);
        assertEquals(fixturePayload, detectedPayload);
    }

    @Test
    public void testCorruptionRejection() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Flip a non-reserved data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!ModuleMatrix.isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}