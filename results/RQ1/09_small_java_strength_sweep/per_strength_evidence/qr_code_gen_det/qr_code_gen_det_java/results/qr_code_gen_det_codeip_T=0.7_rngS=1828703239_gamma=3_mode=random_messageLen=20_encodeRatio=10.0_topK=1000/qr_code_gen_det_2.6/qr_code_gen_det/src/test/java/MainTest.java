import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main completes without throwing any exceptions.
        Main.main(new String[]{});
        // Since Main.main is deterministic and does not perform any I/O, we only need to verify it runs without errors.
    }

    @Test
    public void testRoundtripEncodeDetect() {
        // Encode a payload, then decode it to verify the original text is retrieved.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
    }

    @Test
    public void testASCIIRenderingStability() {
        // Verify that ASCII rendering produces consistent output.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals("""
                     #######.#....####...######...######...######...######...######...######...######
                     #######.#....####...######...######...######...######...######...######...######
                     #######.#....####...######...######...######...######...######...######...######
                     #######.#....####.............####.............####.............####.............
                     #######.#....####.............####.............####.............####.............
                     #######.#....####.............####.............####.............####.............
                     #######.#....####.............####.............####.............####.............
                     .............####.............####.............####.............####.............
                     .............####.............####.............####.............####.............
                     .............####.............####.............####.............####.............
                     .............####.............####.............####.............####.............
                     .............####.............####.............####.............####.............
                     .............####.............####.............####.............####.............
                     .............####.............####.............####.............####.............
                     .............####.............####.............####.............####.............
                     .............####.............####.............####.............####.............
                     .............####.............####.............####.............####.............
                     .............####.............####.............####.............####.............
                     """, asciiRendering);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        // Flip a non-reserved data bit and verify validate and detectPayload fail.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved bit (for example, at position (8, 8))
        matrix[8][8] = !matrix[8][8];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        // Alter a cell in a finder pattern and verify validate and detectPayload fail.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern (for example, at position (3, 3))
        matrix[3][3] = !matrix[3][3];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}