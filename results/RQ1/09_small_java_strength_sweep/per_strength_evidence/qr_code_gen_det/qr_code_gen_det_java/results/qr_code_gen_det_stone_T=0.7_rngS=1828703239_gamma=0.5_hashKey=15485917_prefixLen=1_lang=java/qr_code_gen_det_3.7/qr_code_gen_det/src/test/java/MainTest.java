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

        assertEquals(ascii.lines().count(), 21L, "ASCII rendering must have 21 lines for a 21x21 matrix");
        assertTrue(valid, "Encoded matrix must be valid");
        assertEquals(fixture, detectedPayload, "Decoded payload must match original text after a roundtrip");

        for (String line : ascii.split("\\R")) {
            assertEquals(line.length(), 21, "Each line in the ASCII representation must be 21 characters long");
            for (char ch : line.toCharArray()) {
                assertTrue(ch == '.' || ch == '#', "ASCII rendering must only contain '.' and '#'");
            }
        }
    }

    @Test
    public void testCorruptionRejection_dataCell() {
        String fixture = "HELLO";
        boolean[][] originalMatrix = Main.encodeToMatrix(fixture);
        boolean[][] corruptedMatrix = duplicateMatrix(originalMatrix);

        // Flip a single data bit
        for (int i = 0; i < corruptedMatrix.length; i++) {
            for (int j = 0; j < corruptedMatrix[i].length; j++) {
                if (!ModuleMatrix.isReserved(i, j)) {
                    corruptedMatrix[i][j] = !corruptedMatrix[i][j];
                    break;
                }
            }
        }

        assertFalse(Main.validate(corruptedMatrix), "Corrupted matrix must not validate");
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        }, "Corrupted matrix must throw when decoding payload");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] originalMatrix = Main.encodeToMatrix(fixture);
        boolean[][] corruptedMatrix = duplicateMatrix(originalMatrix);

        // Alter a single cell within a finder pattern
        for (int i = 0; i < corruptedMatrix.length; i++) {
            for (int j = 0; j < corruptedMatrix[i].length; j++) {
                if (ModuleMatrix.isReserved(i, j)) {
                    corruptedMatrix[i][j] = !corruptedMatrix[i][j];
                    break;
                }
            }
        }

        assertFalse(Main.validate(corruptedMatrix), "Finder pattern altered matrix must not validate");
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        }, "Finder pattern altered matrix must throw when decoding payload");
    }

    private boolean[][] duplicateMatrix(boolean[][] original) {
        boolean[][] copy = new boolean[original.length][original[0].length];
        for (int i = 0; i < original.length; i++) {
            System.arraycopy(original[i], 0, copy[i], 0, original[i].length);
        }
        return copy;
    }
}