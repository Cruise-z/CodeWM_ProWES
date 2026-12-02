import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without throwing exceptions
        Main.main(new String[0]);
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
        assertEquals(441, asciiRendering.split("\n").length); // 21 lines + 21 newlines
        assertTrue(isValid, "Matrix validation failed");
        assertEquals(payload, detectedPayload, "Detected payload does not match original");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data cell
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix), "Matrix validation should fail after corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix), "Matrix validation should fail after finder corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}