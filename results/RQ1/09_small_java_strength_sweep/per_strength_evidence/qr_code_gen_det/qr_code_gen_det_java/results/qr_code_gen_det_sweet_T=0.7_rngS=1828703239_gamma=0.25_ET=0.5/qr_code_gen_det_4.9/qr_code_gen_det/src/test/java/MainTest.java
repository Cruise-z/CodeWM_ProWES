
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod_smokeRun() {
        // Call the main method and ensure it returns without exceptions or side effects
        Main.main(new String[]{"test"});
        // No assertions needed unless main() has visible side effects, which it should not.
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload_roundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload must match the original payload after encode and decode cycle.");
    }

    @Test
    public void testRenderAscii_dimensionsAndCharacters() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        // Check dimensions
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length, "Matrix must render with 21 lines for height.");
        for (String line : lines) {
            assertEquals(21, line.length(), "Each line must render with 21 characters for width.");
        }
        // Check that the matrix only contains the expected characters
        for (char c : ascii.toCharArray()) {
            assertTrue(c == '#' || c == '.' || c == '\n', "Matrix must render using only '#', '.', and newline characters.");
        }
    }

    @Test
    public void testValidate_dataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Corrupt one non-reserved data bit
        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[y].length; x++) {
                if (!isReservedOrQuietZoneCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    // Check that the matrix is no longer valid after corruption
                    assertFalse(Main.validate(matrix), "Matrix must invalidate when one data bit is corrupted.");
                    // Restore the bit for further iteration if needed
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testValidate_finderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Corrupt one cell in a finder pattern
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                // Check the outer black
                for (int dy = 0; dy < 7; dy++) {
                    for (int dx = 0; dx < 7; dx++) {
                        boolean expected = (dy % 2 == 0 || dx % 2 == 0);
                        boolean corrupted = !expected;
                        matrix[y + dy][x + dx] = corrupted;
                        // Check that the matrix is no longer valid after corruption
                        assertFalse(Main.validate(matrix), "Matrix must invalidate when one finder pattern cell is corrupted.");
                        // Restore the bit for further iteration if needed
                        matrix[y + dy][x + dx] = expected;
                    }
                }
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