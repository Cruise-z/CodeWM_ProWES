
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod() {
        // Call the main method and ensure it returns normally without exceptions
        Main.main(new String[]{"test"});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        // Encode a payload and then decode it back to ensure correctness
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        // Verify validation passes
        assertTrue(Main.validate(matrix));

        // Verify ASCII rendering dimensions and characters
        String ascii = Main.renderAscii(matrix);
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        // Encode a payload and then corrupt a data cell
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random data bit
        for (int y = 0; y < Main.ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.SIZE; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    // Verify validation fails due to corruption
                    assertFalse(Main.validate(matrix));

                    // Verify decode throws an exception
                    assertThrows(IllegalArgumentException.class, () -> {
                        Main.detectPayload(matrix);
                    });

                    // Restore the bit
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        // Encode a payload
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one of the finder patterns
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                // Modify a cell within the finder pattern
                matrix[y][x] = !matrix[y][x];

                // Verify validation fails due to corruption
                assertFalse(Main.validate(matrix));

                // Verify decode throws an exception
                assertThrows(IllegalArgumentException.class, () -> {
                    Main.detectPayload(matrix);
                });

                // Restore the bit
                matrix[y][x] = !matrix[y][x];
            }
        }

        // Check bottom-left finder pattern
        matrix[14][0] = !matrix[14][0];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        matrix[14][0] = !matrix[14][0];
    }

    private boolean isReservedCell(int row, int col) {
        // Check if cell is within finder pattern or quiet zone
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                if (Math.abs(row - y) <= 4 && Math.abs(col - x) <= 4) {
                    return true;
                }
            }
        }
        return Math.abs(row - 14) <= 4 && col == 0; // Bottom-left finder pattern
    }
}