import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        Main.main(new String[]{});
        // This is a smoke test to ensure the method runs without errors
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertNotNull(ascii, "ASCII rendering failed");
        assertEquals(ascii.length(), 421, "ASCII rendering incorrect size"); // 21 rows * 21 chars + 21 newlines
        assertTrue(valid, "Matrix validation failed");
        assertEquals(fixture, detectedPayload, "Payload detection mismatch");
    }

    @Test
    public void testCorruption() {
        String fixture = "HELLO";
        boolean[][] originalMatrix = Main.encodeToMatrix(fixture);
        
        boolean[][] corruptedMatrix = corruptOneBit(originalMatrix);
        boolean validAfterCorruption = Main.validate(corruptedMatrix);
        
        assertFalse(validAfterCorruption, "Matrix validation should have failed");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        });
        assertNotNull(exception, "Expected IllegalArgumentException for corrupt matrix");
    }

    @Test
    public void testFinderCorruption() {
        String fixture = "HELLO";
        boolean[][] originalMatrix = Main.encodeToMatrix(fixture);
        
        boolean[][] corruptedMatrix = corruptOneFinderCell(originalMatrix);
        boolean validAfterCorruption = Main.validate(corruptedMatrix);
        
        assertFalse(validAfterCorruption, "Matrix validation should have failed");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        });
        assertNotNull(exception, "Expected IllegalArgumentException for corrupt matrix");
    }

    private boolean[][] corruptOneBit(boolean[][] matrix) {
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!isReservedOrFinderCell(matrix, i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    return matrix;
                }
            }
        }
        throw new AssertionError("All cells are reserved");
    }

    private boolean[][] corruptOneFinderCell(boolean[][] matrix) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int[] offsets = {{0, 0}, {0, 14}, {14, 0}}[i];
                int row = offsets[0] + 3;
                int col = offsets[1] + 3;
                matrix[row][col] = !matrix[row][col];
                return matrix;
            }
        }
        throw new AssertionError("All cells are reserved");
    }

    private boolean isReservedOrFinderCell(boolean[][] m, int i, int j) {
        for (int r = 0; r < 3; r++) {
            int[] offsets = {{0, 0}, {0, 14}, {14, 0}}[r];
            if (isWithinRect(i, j, offsets[0], offsets[1], 0, 0, 6, 6)) {
                return true;
            }
        }
        return false;
    }

    private boolean isWithinRect(int i, int j, int offsetX, int offsetY, int startX, int startY, int endX, int endY) {
        return i >= offsetX + startX && i <= offsetX + endX && j >= offsetY + startY && j <= offsetY + endY;
    }
}