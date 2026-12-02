import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        Main.main(new String[]{});
        // This is a smoke test to ensure main runs without throwing exceptions
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertNotNull(matrix, "Matrix should not be null");
        assertNotNull(ascii, "ASCII rendering should not be null");
        assertTrue(valid, "Matrix should be valid after encoding");
        assertEquals(fixture, detectedPayload, "Decoded payload should match the original");
    }

    @Test
    public void testCorruption() {
        String fixture = "HELLO";
        boolean[][] originalMatrix = Main.encodeToMatrix(fixture);
        boolean[][] corruptedMatrix = corruptMatrix(originalMatrix);

        assertFalse(Main.validate(corruptedMatrix), "Corrupted matrix should be invalid");

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        });
        assertNotNull(exception, "Decoding corrupted matrix should throw IllegalArgumentException");
    }

    @Test
    public void testFinderCorruption() {
        String fixture = "HELLO";
        boolean[][] originalMatrix = Main.encodeToMatrix(fixture);
        boolean[][] corruptedMatrix = corruptFinderPattern(originalMatrix, 0, 0);

        assertFalse(Main.validate(corruptedMatrix), "Matrix with corrupted finder pattern should be invalid");

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        });
        assertNotNull(exception, "Decoding matrix with corrupted finder pattern should throw IllegalArgumentException");
    }

    private boolean[][] corruptMatrix(boolean[][] matrix) {
        boolean[][] corruptedMatrix = copyMatrix(matrix);
        for (int i = 0; i < corruptedMatrix.length; i++) {
            for (int j = 0; j < corruptedMatrix[i].length; j++) {
                if (!isReservedCell(i, j)) {
                    corruptedMatrix[i][j] = !corruptedMatrix[i][j];
                    return corruptedMatrix; // Only corrupt one data bit
                }
            }
        }
        throw new AssertionError("Could not corrupt matrix");
    }

    private boolean[][] corruptFinderPattern(boolean[][] matrix, int row, int col) {
        boolean[][] corruptedMatrix = copyMatrix(matrix);
        for (int i = row - 3; i <= row + 3; i++) {
            for (int j = col - 3; j <= col + 3; j++) {
                if (Math.abs(i - row) % 3 != 0 && Math.abs(j - col) % 3 != 0) {
                    corruptedMatrix[i][j] = !corruptedMatrix[i][j];
                    return corruptedMatrix; // Only corrupt one finder pattern bit
                }
            }
        }
        throw new AssertionError("Could not corrupt finder pattern");
    }

    private boolean[][] copyMatrix(boolean[][] original) {
        boolean[][] copy = new boolean[original.length][];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i].clone();
        }
        return copy;
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 8 && col < 8) || // Top-left
               (row < 8 && col >= 14) || // Top-right
               (row >= 14 && col < 8) ||   // Bottom-left
               (Math.abs(row - 0) <= 4 && Math.abs(col - 0) <= 4) || // Quiet zone top-left
               (Math.abs(row - 0) <= 4 && Math.abs(col - 14) <= 4) || // Quiet zone top-right
               (Math.abs(row - 14) <= 4 && Math.abs(col - 0) <= 4);   // Quiet zone bottom-left
    }
}