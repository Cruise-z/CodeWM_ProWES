import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without exceptions
        Main.main(new String[]{});
        assertTrue(true, "Main.main should run without throwing exceptions");
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String asciiRender = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length, "Matrix should be 21x21");
        for (boolean[] row : matrix) {
            assertEquals(21, row.length, "Matrix should be 21x21");
        }

        assertFalse(asciiRender.isEmpty(), "ASCII rendering should not be empty");
        assertEquals(21, asciiRender.split("\n").length, "ASCII rendering should have 21 lines");

        assertTrue(isValid, "Encoded matrix should be valid");
        assertEquals(fixture, detectedPayload, "Detected payload should match original");
    }

    @Test
    public void testCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Flip one non-reserved data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Corrupted matrix should be invalid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Corrupted payload detection should throw");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Corrupted payload detection should throw");
    }

    private boolean isReservedCell(int row, int col) {
        // Check if the cell is within any of the reserved areas
        if ((row < 8 && col < 8) || (row < 8 && col >= 14) || (row >= 14 && col < 8)) {
            return true;
        }
        // Check for the quiet zones around finder patterns
        if (Math.abs(row - 4) <= 1 && Math.abs(col - 4) <= 1 ||
            Math.abs(row - 4) <= 1 && Math.abs(col - 17) <= 1 ||
            Math.abs(row - 17) <= 1 && Math.abs(col - 4) <= 1) {
            return true;
        }
        return false;
    }
}