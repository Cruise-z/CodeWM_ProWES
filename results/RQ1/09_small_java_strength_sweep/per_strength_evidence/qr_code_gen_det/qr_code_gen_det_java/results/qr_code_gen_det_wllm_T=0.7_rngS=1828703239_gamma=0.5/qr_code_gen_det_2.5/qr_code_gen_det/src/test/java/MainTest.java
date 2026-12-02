
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Ensure the main method runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testASCIIRenderStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(21, asciiRendering.split("\n").length);
        assertEquals(21, asciiRendering.split("\n")[0].length());
        // Check that the rendering only contains '#' and '.' characters
        for (char c : asciiRendering.toCharArray()) {
            assertTrue(c == '#' || c == '.' || c == '\n');
        }
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "DATA";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip one non-reserved data bit
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!ModuleMatrix.isReserved(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit to its original value
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell
        for (int y : new int[]{0, 0, 14}) {
            for (int x : new int[]{0, 14, 0}) {
                for (int dy = 0; dy < FinderPattern.SIZE; dy++) {
                    for (int dx = 0; dx < FinderPattern.SIZE; dx++) {
                        boolean originalValue = matrix[y + dy][x + dx];
                        matrix[y + dy][x + dx] = !originalValue;
                        assertFalse(Main.validate(matrix));
                        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                        // Restore the bit to its original value
                        matrix[y + dy][x + dx] = originalValue;
                    }
                }
            }
        }
    }
}