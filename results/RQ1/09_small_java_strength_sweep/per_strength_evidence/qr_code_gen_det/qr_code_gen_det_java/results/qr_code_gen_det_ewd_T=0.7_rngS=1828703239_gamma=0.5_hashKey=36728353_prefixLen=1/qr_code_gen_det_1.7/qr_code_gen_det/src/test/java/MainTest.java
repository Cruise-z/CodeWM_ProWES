import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(isValid, "Matrix should be valid after encoding");
        assertEquals(payload, detectedPayload, "Decoded payload should match the original");
        assertEquals(21 * 21, asciiRendering.chars().filter(c -> c == '\n' || c == '#' || c == '.').count(), "ASCII rendering should have correct characters and lines");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit in the matrix
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                if (!ModuleMatrix.isReserved(r, c)) {
                    matrix[r][c] = !matrix[r][c];
                    assertFalse(Main.validate(matrix), "Matrix should be invalid after data bit flip");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding invalid matrix should throw exception");
                    matrix[r][c] = !matrix[r][c]; // Flip back to original state
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        FinderPattern fp = new FinderPattern();

        // Alter one cell in each finder pattern
        for (int position : ModuleMatrix.FINDER_POSITIONS) {
            for (int dr = 0; dr < 7; dr++) {
                for (int dc = 0; dc < 7; dc++) {
                    if (!fp.PATTERN[dr][dc]) {
                        matrix[position + dr][position + dc] = !matrix[position + dr][position + dc];
                        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder cell alteration");
                        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding invalid matrix should throw exception");
                        matrix[position + dr][position + dc] = fp.PATTERN[dr][dc]; // Restore original state
                    }
                }
            }
        }
    }
}