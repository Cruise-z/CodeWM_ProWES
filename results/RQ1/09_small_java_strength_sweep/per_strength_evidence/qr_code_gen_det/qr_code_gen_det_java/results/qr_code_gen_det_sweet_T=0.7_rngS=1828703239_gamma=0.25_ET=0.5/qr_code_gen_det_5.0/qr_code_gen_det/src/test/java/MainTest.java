
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod_smokeRun() {
        // Call the main method and ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload_roundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixture, detectedPayload, "Detected payload must match the original payload after encode and decode.");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII must not be null.");
        assertFalse(ascii.isEmpty(), "Rendered ASCII must not be empty.");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII must have exactly 21 lines for a 21x21 matrix.");
    }

    @Test
    public void testValidate_dataCellCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        // Flip a random data bit in the matrix to introduce corruption
        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[y].length; x++) {
                if (!isReservedOrQuietZoneCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    // Check that the matrix is no longer valid after corruption
                    assertFalse(Main.validate(matrix), "Matrix must be invalid after data cell corruption.");
                    // Check that detectPayload throws an exception after corruption
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "DetectPayload must throw IllegalArgumentException for corrupt matrix.");
                    // Restore the bit to its original state before continuing
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testValidate_finderPatternCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        // Identify the center cell of the top-left finder pattern and modify it to introduce corruption
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                // Top-left cell of the outer black
                matrix[y + 4][x + 4] = !matrix[y + 4][x + 4];
                // Check that the matrix is no longer valid after corruption
                assertFalse(Main.validate(matrix), "Matrix must be invalid after finder pattern corruption.");
                // Check that detectPayload throws an exception after corruption
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "DetectPayload must throw IllegalArgumentException for corrupt matrix.");
                // Restore the bit to its original state before continuing
                matrix[y + 4][x + 4] = !matrix[y + 4][x + 4];
            }
        }
    }

    private boolean isReservedOrQuietZoneCell(int y, int x) {
        // Check top-left 9x9 block (including quiet zones)
        if ((Math.abs(y - 4) <= 4 && Math.abs(x - 4) <= 4)) {
            return true;
        }
        // Check top-right 9x9 block (including quiet zones)
        if ((Math.abs(y - 4) <= 4 && Math.abs(x - 14 + 4) <= 4)) {
            return true;
        }
        // Check bottom-left 9x9 block (including quiet zones)
        if ((Math.abs(y - 14 + 4) <= 4 && Math.abs(x - 4) <= 4)) {
            return true;
        }
        return false;
    }
}