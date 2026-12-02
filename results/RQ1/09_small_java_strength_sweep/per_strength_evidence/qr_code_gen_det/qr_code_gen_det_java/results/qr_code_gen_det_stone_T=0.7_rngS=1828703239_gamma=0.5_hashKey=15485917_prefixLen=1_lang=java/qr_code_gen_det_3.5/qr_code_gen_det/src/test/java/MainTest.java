import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main does not produce output, we just verify it runs normally
    }

    @Test
    public void testRoundtrip() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Validate the matrix
        assertTrue(Main.validate(matrix), "Matrix validation failed");

        // Render the matrix for verification (not critical to the test)
        String asciiRepresentation = Main.renderAscii(matrix);
        assertNotNull(asciiRepresentation, "ASCII rendering failed");
        assertFalse(asciiRepresentation.isEmpty(), "ASCII rendering produced no output");

        // Detect the payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixturePayload, detectedPayload, "Payload detection mismatch after encoding");
    }

    @Test
    public void testCorruption() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Flip one non-reserved data bit to introduce corruption
        for (int row = 0; row < 21; row++) {
            for (int col = 0; col < 21; col++) {
                if (!isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    break;
                }
            }
        }

        // Validate the corrupted matrix
        assertFalse(Main.validate(matrix), "Corrupted matrix should fail validation");

        // Detect the payload (should throw exception)
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Expected an exception message for corrupt matrix");
    }

    @Test
    public void testFinderCorruption() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        // Validate the corrupted matrix
        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should fail validation");

        // Detect the payload (should throw exception)
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Expected an exception message for corrupt matrix");
    }

    private boolean isReserved(int row, int col) {
        int[] finderPositions = {0, 6, 12};
        for (int pos : finderPositions) {
            if ((Math.abs(row - pos) <= 3) && (Math.abs(col - pos) <= 3) &&
                !((Math.abs(row - pos) <= 2) && (Math.abs(col - pos) <= 2) &&
                  !((Math.abs(row - pos) <= 1) && (Math.abs(col - pos) <= 1)) &&
                  (!((row == pos) && (col == pos)))))
                return true;
        }
        return false;
    }
}