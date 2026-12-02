import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Run the main method to ensure it executes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String rendered = Main.renderAscii(matrix);
        assertTrue(rendered.length() > 0, "Rendered ASCII should not be empty");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix should be valid");

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Decoded payload should match the original");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Initial matrix should be valid");

        // Flip a data bit to corrupt the matrix
        int size = matrix.length;
        boolean flipped = false;
        for (int row = 0; row < size && !flipped; row++) {
            for (int col = 0; col < size && !flipped; col++) {
                if (!ModuleMatrix.isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    flipped = true;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Corrupted matrix should be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception should have a message");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Initial matrix should be valid");

        // Corrupt a finder pattern
        int size = matrix.length;
        int finderX = 0;
        int finderY = 0;
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                matrix[finderX + row][finderY + col] = !matrix[finderX + row][finderY + col];
            }
        }

        assertFalse(Main.validate(matrix), "Corrupted matrix should be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception should have a message");
    }
}