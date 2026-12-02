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
        // This test checks the roundtrip encoding and decoding functionality.
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(fixture, decodedPayload, "Decoded payload should match the original payload");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        // This test checks the rejection of a matrix with a flipped data bit.
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        // Flip a non-reserved data bit
        matrix[1][1] = !matrix[1][1];
        assertFalse(Main.validate(matrix), "Matrix with flipped data bit should be invalid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                "Decoding matrix with flipped data bit should throw IllegalArgumentException");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        // This test checks the rejection of a matrix with a corrupted finder pattern.
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        // Corrupt the top-left finder pattern
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                "Decoding matrix with corrupted finder pattern should throw IllegalArgumentException");
    }

    @Test
    public void testAsciiRenderingStability() {
        // This test checks the stability and dimensions of ASCII rendering.
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String asciiRendering = Main.renderAscii(matrix);
        assertNotNull(asciiRendering, "ASCII rendering should not be null");
        assertEquals(21, asciiRendering.split("\n").length, "ASCII rendering should have 21 lines");
        for (String line : asciiRendering.split("\n")) {
            assertEquals(21, line.length(), "Each line of ASCII rendering should have 21 characters");
            assertTrue(line.matches("[.#]+"), "Each character in ASCII rendering should be '#' or '.'");
        }
    }
}