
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
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "PAYLOAD";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit to simulate corruption
        for (int y : new int[]{0, 7, 14}) {
            for (int x : new int[]{0, 7, 14}) {
                // Avoid flipping reserved cells
                if (Math.abs(y - 7) > 1 || Math.abs(x - 7) > 1) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        for (int y : new int[]{0, 0, 14}) {
            for (int x : new int[]{0, 14, 0}) {
                // Alter a cell within the finder pattern
                if (y < 7 && x < 7) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}