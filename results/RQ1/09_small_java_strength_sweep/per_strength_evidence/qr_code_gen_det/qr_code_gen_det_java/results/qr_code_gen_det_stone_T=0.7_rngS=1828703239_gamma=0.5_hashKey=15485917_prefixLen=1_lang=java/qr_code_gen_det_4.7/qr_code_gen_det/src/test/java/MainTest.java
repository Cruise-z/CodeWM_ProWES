import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        Main.main(new String[]{});
        // This is a smoke test to ensure the Main main() method runs without throwing exceptions.
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertNotNull(ascii, "ASCII rendering should produce a non-null String");
        assertEquals(ascii.length(), 421, "ASCII rendering for a 21x21 matrix should have 421 characters (21*21 + 21 newlines)");

        assertTrue(valid, "Matrix validation failed");
        assertEquals(fixture, detectedPayload, "Payload detection mismatch after encoding, validation, and decoding");

        for (char c : ascii.toCharArray()) {
            assertTrue(c == '.' || c == '#', "ASCII rendering must only contain '.' and '#'");
        }
        for (int i = 0; i < 421; i += 21) {
            assertEquals('\n', ascii.charAt(i + 21 - 1), "Each line in the ASCII representation should be 21 characters long ending with newline");
        }
    }

    @Test
    public void testCorruption() {
        String fixture = "WORLD";
        boolean[][] originalMatrix = Main.encodeToMatrix(fixture);
        
        boolean[][] corruptedMatrix = corruptOneBit(originalMatrix);
        
        assertFalse(Main.validate(corruptedMatrix), "Corrupted matrix should fail validation");
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        });
        assertNotNull(e.getMessage(), "Decoding corrupted matrix should throw with non-null error message");
    }

    @Test
    public void testFinderCorruption() {
        String fixture = "TEST";
        boolean[][] originalMatrix = Main.encodeToMatrix(fixture);
        
        boolean[][] corruptedMatrix = corruptOneFinderCell(originalMatrix);
        
        assertFalse(Main.validate(corruptedMatrix), "Matrix with corrupted finder pattern should fail validation");
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        });
        assertNotNull(e.getMessage(), "Decoding matrix with corrupted finder pattern should throw with non-null error message");
    }

    private boolean[][] copyMatrix(boolean[][] original) {
        boolean[][] copy = new boolean[original.length][];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i].clone();
        }
        return copy;
    }

    private boolean[][] corruptOneBit(boolean[][] original) {
        boolean[][] corrupted = copyMatrix(original);
        
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!isReservedOrFinderCell(corrupted, i, j)) {
                    corrupted[i][j] = !corrupted[i][j];
                    return corrupted;
                }
            }
        }
        throw new AssertionError("All cells are reserved");
    }

    private boolean[][] corruptOneFinderCell(boolean[][] original) {
        boolean[][] corrupted = copyMatrix(original);
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int[] offsets = {{0, 0}, {0, 14}, {14, 0}}[i];
                int row = offsets[0] + 3;
                int col = offsets[1] + 3;
                corrupted[row][col] = !corrupted[row][col];
                return corrupted;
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