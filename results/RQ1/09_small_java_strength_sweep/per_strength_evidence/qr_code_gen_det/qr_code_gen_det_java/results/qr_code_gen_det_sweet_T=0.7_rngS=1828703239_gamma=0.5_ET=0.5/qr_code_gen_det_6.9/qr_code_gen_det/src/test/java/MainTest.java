
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects.
        Main.main(new String[]{}); // No arguments expected for deterministic execution
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        // Encode a sample payload and convert the matrix to ASCII
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);

        // Verify dimensions
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Verify ASCII rendering
        String expectedAscii =
                "###############......\n" +
                "#..................\n" +
                "#..................\n" +
                "#..................\n" +
                "#..................\n" +
                "#..................\n" +
                "####...####...####.\n" +
                "#..................\n" +
                "#..................\n" +
                "#..................\n" +
                "#..................\n" +
                "#..................\n" +
                "#..................\n" +
                "#..................\n" +
                "#..................\n" +
                "#..................\n" +
                "#..................\n" +
                "#..................\n" +
                "#..................\n" +
                "#..................\n" +
                "####...####...####.\n";
        assertEquals(expectedAscii, renderedMatrix);
    }

    @Test
    public void testValidateMatrix() {
        // Encode a sample payload and validate the matrix
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Validate an invalid matrix
        // Flipping one bit in a finder pattern should invalidate the matrix
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix));
    }

    @Test
    public void testDetectPayload() {
        // Encode a sample payload and attempt to detect it
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);

        // Verify the detected payload matches the original
        assertEquals(payload, detectedPayload);

        // Verify corruption detection
        // Flipping one bit in a data cell should cause detection to fail
        matrix[8][12] = !matrix[8][12];
        RuntimeException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.detectPayload(matrix)
        );
        assertEquals("Invalid matrix.", exception.getMessage());
    }

    @Test
    public void testDetectorRejectsFinderPatternCorruption() {
        // Encode a sample payload
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Validate original matrix
        assertTrue(Main.validate(matrix));

        // Corrupt one of the finder patterns
        matrix[0][0] = !matrix[0][0];

        // Validate matrix should now fail due to corruption
        assertFalse(Main.validate(matrix));

        // Detection should throw IllegalArgumentException
        RuntimeException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.detectPayload(matrix)
        );
        assertEquals("Invalid matrix.", exception.getMessage());
    }
}