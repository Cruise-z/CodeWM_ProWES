import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main.main should be side-effect free and return without errors, we assume success here
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String asciiRender = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length, "Matrix height should be 21");
        for (boolean[] row : matrix) {
            assertEquals(21, row.length, "Matrix width should be 21");
        }

        assertNotNull(asciiRender, "ASCII rendering should not be null");
        assertFalse(asciiRender.isEmpty(), "ASCII rendering should not be empty");

        assertTrue(valid, "Matrix should be valid after encoding");
        assertEquals(fixture, detectedPayload, "Detected payload should match the original");
    }

    @Test
    public void testDataCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Flip one bit in a non-reserved data cell
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!ModuleMatrix.isReservedCell(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    break; // Only flip one bit for the test
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix with flipped data bit should be invalid");

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.detectPayload(matrix),
            "Decoding matrix with flipped data bit should throw IllegalArgumentException"
        );
        assertNotNull(exception.getMessage(), "Exception should have a non-null message");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid");

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.detectPayload(matrix),
            "Decoding matrix with corrupted finder pattern should throw IllegalArgumentException"
        );
        assertNotNull(exception.getMessage(), "Exception should have a non-null message");
    }
}

class ModuleMatrix {
    static boolean isReservedCell(int x, int y) {
        // Check if cell (x,y) is within any of the reserved areas
        if ((x >= 0 && x <= 6 && y >= 0 && y <= 6) || // Top-left finder pattern
            (x >= 14 && x <= 20 && y >= 0 && y <= 6) || // Top-right finder pattern
            (x >= 0 && x <= 6 && y >= 14 && y <= 20)) { // Bottom-left finder pattern
            return true;
        }
        // Check for quiet zones (1-cell white area around finder patterns)
        if ((x >= -1 && x <= 7 && y >= -1 && y <= 7) || // Top-left finder pattern quiet zone
            (x >= 13 && x <= 21 && y >= -1 && y <= 7) || // Top-right finder pattern quiet zone
            (x >= -1 && x <= 7 && y >= 13 && y <= 21)) { // Bottom-left finder pattern quiet zone
            return true;
        }
        return false;
    }
}