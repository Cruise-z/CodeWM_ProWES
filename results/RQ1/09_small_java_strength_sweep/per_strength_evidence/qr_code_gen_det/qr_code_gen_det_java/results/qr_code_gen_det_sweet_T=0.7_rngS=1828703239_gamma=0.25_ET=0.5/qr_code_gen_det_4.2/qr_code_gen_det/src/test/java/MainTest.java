
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod_smokeRun() {
        // Call the main method and ensure it returns without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload_roundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload must match the original payload after encode and decode.");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII must not be null.");
        assertFalse(ascii.isEmpty(), "Rendered ASCII must not be empty.");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII must have exactly 21 lines for a 21x21 matrix.");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix must be valid after encoding a payload.");
    }

    @Test
    public void testDataCellCorruption_rejectsMatrix() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one data cell
        for (int y = 0; y < Main.ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.SIZE; x++) {
                if (!isReserved(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix must be invalid after corrupting a data cell.");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "DetectPayload must throw IllegalArgumentException for invalid matrix.");
    }

    @Test
    public void testFinderPatternCorruption_rejectsMatrix() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one finder pattern cell
        for (int dy = -1; dy <= 6; dy++) {
            for (int dx = -1; dx <= 6; dx++) {
                // Top-left finder pattern at (0,0)
                int y = 0 + dy;
                int x = 0 + dx;
                if (y >= 0 && y < Main.ModuleMatrix.SIZE && x >= 0 && x < Main.ModuleMatrix.SIZE) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix must be invalid after corrupting a finder pattern.");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "DetectPayload must throw IllegalArgumentException for invalid matrix.");
    }

    private boolean isReserved(int row, int col) {
        // Check if the cell is part of a finder pattern or quiet zone
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                // Check top-left, top-right, bottom-left patterns plus bottom-left again
                if (Math.abs(row - y) <= 4 && Math.abs(col - x) <= 4) {
                    return true;
                }
            }
        }
        return false;
    }
}