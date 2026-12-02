import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without throwing exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, ascii.split("\n").length); // 21 lines for 21x21 matrix
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length()); // Each line has 21 characters
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Invalid character in ASCII rendering");
            }
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one non-reserved data bit
        for (int row = 0; row < Main.ModuleMatrix.MATRIX_SIZE; row++) {
            for (int col = 0; col < Main.ModuleMatrix.MATRIX_SIZE; col++) {
                if (!Main.ModuleMatrix.isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    assertFalse(Main.validate(matrix));
                    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                        Main.detectPayload(matrix);
                    });
                    assertEquals("Invalid matrix", exception.getMessage());
                    // Restore the bit to original state
                    matrix[row][col] = !matrix[row][col];
                    break; // Only need to corrupt one bit for this test
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                matrix[r][c] = !matrix[r][c]; // Alter top-left finder pattern
                assertFalse(Main.validate(matrix));
                Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                    Main.detectPayload(matrix);
                });
                assertEquals("Invalid matrix", exception.getMessage());
                // Restore the cell to original state
                matrix[r][c] = !matrix[r][c];
                break; // Only need to corrupt one cell for this test
            }
        }
    }
}