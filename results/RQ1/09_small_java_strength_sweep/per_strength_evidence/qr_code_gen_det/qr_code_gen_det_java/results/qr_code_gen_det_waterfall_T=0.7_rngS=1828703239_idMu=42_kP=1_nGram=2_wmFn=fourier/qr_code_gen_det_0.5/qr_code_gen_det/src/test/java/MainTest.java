import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Smoke test to ensure Main.main runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String rendered = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding");
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Decoded payload should match original");
        assertEquals(21, rendered.split("\n").length, "Rendered ASCII should have 21 lines");
        for (String line : rendered.split("\n")) {
            assertEquals(21, line.length(), "Each line should have 21 characters");
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a data bit
        matrix[1][1] = !matrix[1][1];
        assertFalse(Main.validate(matrix), "Matrix should be invalid after data bit flip");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding invalid matrix should throw exception");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Matrix should be invalid after altering finder pattern");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding matrix with altered finder pattern should throw exception");
    }
}