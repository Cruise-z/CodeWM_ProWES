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
            assertEquals('\n', ascii.charAt(i + 21 - 1), "Each line in the ASCII representation should be 21 characters long ending in a newline");
        }
    }

    @Test
    public void testDetectCorruptedDataBit() {
        String fixture = "HELLO";
        boolean[][] originalMatrix = Main.encodeToMatrix(fixture);
        
        boolean[][] corruptedMatrix = corruptOneNonReservedBit(originalMatrix);
        
        assertFalse(Main.validate(corruptedMatrix), "Corrupted matrix should fail validation");
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        }, "Decoding a corrupted matrix should throw IllegalArgumentException");
    }

    @Test
    public void testDetectCorruptedFinderCell() {
        String fixture = "HELLO";
        boolean[][] originalMatrix = Main.encodeToMatrix(fixture);
        
        boolean[][] corruptedMatrix = corruptOneFinderCell(originalMatrix);
        
        assertFalse(Main.validate(corruptedMatrix), "Corrupted finder pattern matrix should fail validation");
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        }, "Decoding a matrix with corrupted finder pattern should throw IllegalArgumentException");
    }

    private boolean[][] copyMatrix(boolean[][] original) {
        boolean[][] copy = new boolean[original.length][];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i].clone();
        }
        return copy;
    }

    private boolean[][] corruptOneNonReservedBit(boolean[][] original) {
        boolean[][] copy = copyMatrix(original);
        
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!isReservedOrFinderCell(copy, i, j)) {
                    copy[i][j] = !copy[i][j];
                    return copy;
                }
            }
        }
        throw new AssertionError("All cells are reserved");
    }

    private boolean[][] corruptOneFinderCell(boolean[][] original) {
        boolean[][] copy = copyMatrix(original);
        
        for (int i = 0; i < 3; i++) {
            int[] offsets = {{0, 0}, {0, 14}, {14, 0}}[i];
            for (int r = offsets[0]; r < offsets[0] + 7; r++) {
                for (int c = offsets[1]; c < offsets[1] + 7; c++) {
                    copy[r][c] = !copy[r][c];
                    return copy;
                }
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