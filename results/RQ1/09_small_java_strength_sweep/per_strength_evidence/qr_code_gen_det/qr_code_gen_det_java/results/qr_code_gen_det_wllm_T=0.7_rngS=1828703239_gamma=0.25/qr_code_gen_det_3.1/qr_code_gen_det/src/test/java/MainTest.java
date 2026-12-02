
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload does not match original payload after encode and detect");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII representation should not be null");
        assertFalse(ascii.isEmpty(), "Rendered ASCII representation should not be empty");

        boolean valid = Main.validate(matrix);
        assertTrue(valid, "Matrix validation should pass after successful encode and detect");
    }

    @Test
    public void testCorruptionRejectionDataCellFlip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit in the matrix to introduce corruption
        for (int y = 0; y < Main.ModuleMatrix.MATRIX_SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.MATRIX_SIZE; x++) {
                // Avoid flipping reserved cells
                if (!isReservedCell(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix validation should fail after data bit corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw IllegalArgumentException after data bit corruption");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter one cell in a finder pattern to introduce corruption
        Main.FinderPattern.apply(matrix, 0, 0); // This will flip the center cell, corrupting the finder pattern

        assertFalse(Main.validate(matrix), "Matrix validation should fail after finder pattern corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw IllegalArgumentException after finder pattern corruption");
    }

    private boolean isReservedCell(int x, int y) {
        return Main.FinderPattern.validate(Main.ModuleMatrix.newMatrix(Main.ModuleMatrix.MATRIX_SIZE), x, y);
    }
}