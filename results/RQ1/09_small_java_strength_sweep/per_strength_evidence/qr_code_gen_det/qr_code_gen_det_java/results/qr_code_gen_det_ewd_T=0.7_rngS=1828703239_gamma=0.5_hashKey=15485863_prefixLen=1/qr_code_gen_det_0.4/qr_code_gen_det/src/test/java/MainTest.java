import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Encoded and detected payload should match");
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(21, asciiRendering.split("\n").length, "ASCII rendering should have 21 lines");
        assertEquals(21 * 22, asciiRendering.length(), "ASCII rendering should have 21*22 characters including newlines");
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Valid matrix should pass validation");

        // Corrupt a data cell
        matrix[8][8] = !matrix[8][8];
        assertFalse(Main.validate(matrix), "Corrupted matrix should fail validation");
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        boolean[][] corruptedMatrix = copyMatrix(matrix);

        // Flip a data bit
        corruptedMatrix[8][8] = !corruptedMatrix[8][8];
        assertFalse(Main.validate(corruptedMatrix), "Corrupted matrix should fail validation");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        });
        assertNotNull(exception, "Detecting corrupted matrix should throw IllegalArgumentException");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        boolean[][] corruptedMatrix = copyMatrix(matrix);

        // Alter a finder pattern cell
        corruptedMatrix[0][0] = !corruptedMatrix[0][0];
        assertFalse(Main.validate(corruptedMatrix), "Matrix with corrupted finder pattern should fail validation");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        });
        assertNotNull(exception, "Detecting matrix with corrupted finder pattern should throw IllegalArgumentException");
    }

    private boolean[][] copyMatrix(boolean[][] original) {
        boolean[][] copy = new boolean[original.length][original[0].length];
        for (int i = 0; i < original.length; i++) {
            System.arraycopy(original[i], 0, copy[i], 0, original[i].length);
        }
        return copy;
    }
}