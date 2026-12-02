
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

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix must be valid after encoding a payload.");
    }

    @Test
    public void testDataCellCorruption_rejectsMatrix() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Corrupt one data cell
        for (int y = 0; y < Main.ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.SIZE; x++) {
                if (!isFinderOrQuietZoneCell(matrix, y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        // Matrix should no longer be valid after corruption
        assertFalse(Main.validate(matrix), "Matrix must be invalid after data cell corruption.");

        // Decoding should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Decoding corrupted matrix must throw IllegalArgumentException.");
    }

    @Test
    public void testFinderPatternCorruption_rejectsMatrix() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Corrupt one cell in a finder pattern
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                // Check the validity of the finder pattern at the given position
                for (int dy = 0; dy < Main.FinderPattern.FINDER_SIZE; dy++) {
                    for (int dx = 0; dx < Main.FinderPattern.FINDER_SIZE; dx++) {
                        boolean isReserved = (dy == 0 || dy == Main.FinderPattern.FINDER_SIZE - 1 || dx == 0 || dx == Main.FinderPattern.FINDER_SIZE - 1)
                                || (dy > 1 && dy < Main.FinderPattern.FINDER_SIZE - 2 && dx > 1 && dx < Main.FinderPattern.FINDER_SIZE - 2);

                        if (isReserved) {
                            matrix[y + dy][x + dx] = !matrix[y + dy][x + dx];
                            break;
                        }
                    }
                }
            }
        }

        // Matrix should no longer be valid after corruption
        assertFalse(Main.validate(matrix), "Matrix must be invalid after finder pattern corruption.");

        // Decoding should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Decoding corrupted matrix must throw IllegalArgumentException.");
    }

    private boolean isFinderOrQuietZoneCell(boolean[][] matrix, int row, int col) {
        Main.FinderPattern fp = new Main.FinderPattern();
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