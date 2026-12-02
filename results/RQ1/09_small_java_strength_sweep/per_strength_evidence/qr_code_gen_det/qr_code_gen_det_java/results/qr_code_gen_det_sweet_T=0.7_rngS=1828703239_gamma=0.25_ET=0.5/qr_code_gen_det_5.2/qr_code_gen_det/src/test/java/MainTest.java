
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
                if (!isReservedOrUsedFinderZone(matrix, y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    // After corrupting, check the validity and decoding should fail
                    assertFalse(Main.validate(matrix), "Matrix must be invalid after data corruption.");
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
        // Choose one FinderPattern (top-left)
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                // Temporarily invert a FinderPattern bit
                matrix[y][x] = !matrix[y][x];
                // After corrupting, check the validity and decoding should fail
                assertFalse(Main.validate(matrix), "Matrix must be invalid after FinderPattern corruption.");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "DetectPayload must throw IllegalArgumentException for corrupt matrix.");
                // Restore the bit to its original state before continuing
                matrix[y][x] = !matrix[y][x];
            }
        }
    }

    private boolean isReservedOrUsedFinderZone(boolean[][] matrix, int y, int x) {
        // Check top-left 9x9 block (including quiet zones)
        if (((-1 <= y && y <= 7) && (-1 <= x && x <= 7)) ||
            // Check top-right 9x9 block (including quiet zones)
            ((-1 <= y && y <= 7) && (6 <= x && x <= 16)) ||
            // Check bottom-left 9x9 block (including quiet zones)
            ((6 <= y && y <= 16) && (-1 <= x && x <= 7))) {
            return true;
        }
        return false;
    }
}