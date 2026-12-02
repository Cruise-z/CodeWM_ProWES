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
        assertEquals(payload, detectedPayload, "Payload should match after encode and detect");
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "WORLD";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String[] lines = ascii.split("\n");
        assertEquals(Main.MATRIX_SIZE, lines.length, "ASCII representation should have 21 lines");
        for (String line : lines) {
            assertEquals(Main.MATRIX_SIZE, line.length(), "Each line in ASCII representation should have 21 characters");
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Characters in ASCII representation should be either '#' or '.'");
            }
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a non-reserved data bit
        for (int y = 0; y < Main.MATRIX_SIZE; y++) {
            for (int x = 0; x < Main.MATRIX_SIZE; x++) {
                if (!new Main.ModuleMatrix().isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix), "Matrix should be invalid after data cell corruption");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw on invalid matrix");
                    // Restore the bit for further tests
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "CHECK";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a cell in the top-left finder pattern
        for (int y = 0; y < Main.FINDER_SIZE; y++) {
            for (int x = 0; x < Main.FINDER_SIZE; x++) {
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix), "Matrix should be invalid after finder pattern corruption");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw on invalid matrix");
                // Restore the bit for further tests
                matrix[y][x] = !matrix[y][x];
            }
        }
    }
}