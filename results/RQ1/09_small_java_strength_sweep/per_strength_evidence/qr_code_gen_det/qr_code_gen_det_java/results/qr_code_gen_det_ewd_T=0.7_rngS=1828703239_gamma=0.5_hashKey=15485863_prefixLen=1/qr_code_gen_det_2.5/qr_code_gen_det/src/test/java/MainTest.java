import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test just ensures that Main.main() runs without throwing any exceptions.
        Assertions.assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));

        // Flip a single data bit to introduce corruption
        int[][] dataCells = {{8, 8}}; // Example data cell
        matrix[dataCells[0][0]][dataCells[0][1]] = !matrix[dataCells[0][0]][dataCells[0][1]];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));

        // Alter a single cell in the top-left finder pattern to introduce corruption
        int row = 0, col = 0; // Top-Left corner of the top-left finder pattern
        matrix[row][col] = !matrix[row][col];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Expected ASCII representation based on the matrix content
        String[] expectedRows = {
            "###################.....",
            "#....................#",
            "#....................#",
            "#....................#",
            "###################.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####.....",
            ".....####.....####....."
        };
        
        Assertions.assertEquals(String.join("\n", expectedRows), ascii.trim());
    }
}