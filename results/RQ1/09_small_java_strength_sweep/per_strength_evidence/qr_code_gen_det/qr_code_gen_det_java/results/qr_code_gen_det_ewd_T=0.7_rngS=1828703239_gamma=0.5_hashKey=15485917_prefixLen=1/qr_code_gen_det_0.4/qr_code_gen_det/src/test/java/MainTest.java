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
        String asciiRender = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload, "Detected payload does not match the original payload");
        assertTrue(isValid, "Matrix is not valid after encoding and detecting");
        assertNotNull(asciiRender, "ASCII rendering should not be null");
        assertEquals(21, asciiRender.split("\n").length, "ASCII rendering should have 21 lines");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a data cell
        matrix[1][1] = !matrix[1][1];

        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Corrupted matrix should not be decodable");

        assertFalse(Main.validate(matrix), "Corrupted matrix should not be valid");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Corrupted matrix should not be decodable");

        assertFalse(Main.validate(matrix), "Corrupted matrix should not be valid");
    }
}