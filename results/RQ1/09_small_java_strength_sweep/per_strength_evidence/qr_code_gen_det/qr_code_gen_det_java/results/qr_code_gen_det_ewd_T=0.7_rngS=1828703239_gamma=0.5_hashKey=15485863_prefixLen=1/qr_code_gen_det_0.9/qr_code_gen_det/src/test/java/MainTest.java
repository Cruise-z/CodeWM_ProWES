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
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertNotNull(rendered, "Rendered ASCII should not be null");
        assertFalse(rendered.isEmpty(), "Rendered ASCII should not be empty");
        assertTrue(isValid, "Matrix should be valid");
        assertEquals(payload, detectedPayload, "Detected payload should match original payload");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit in the matrix
        for (int row = 0; row < ModuleMatrix.SIZE; row++) {
            for (int col = 0; col < ModuleMatrix.SIZE; col++) {
                if (!ModuleMatrix.isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertFalse(Main.validate(matrix));
                    // Restore the bit to continue testing other bits
                    matrix[row][col] = !matrix[row][col];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        matrix[2][2] = !matrix[2][2];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        // Restore the cell
        matrix[2][2] = !matrix[2][2];

        // Alter a cell in the top-right finder pattern
        matrix[2][ModuleMatrix.SIZE - 5] = !matrix[2][ModuleMatrix.SIZE - 5];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        // Restore the cell
        matrix[2][ModuleMatrix.SIZE - 5] = !matrix[2][ModuleMatrix.SIZE - 5];

        // Alter a cell in the bottom-left finder pattern
        matrix[ModuleMatrix.SIZE - 5][2] = !matrix[ModuleMatrix.SIZE - 5][2];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        // Restore the cell
        matrix[ModuleMatrix.SIZE - 5][2] = !matrix[ModuleMatrix.SIZE - 5][2];
    }
}