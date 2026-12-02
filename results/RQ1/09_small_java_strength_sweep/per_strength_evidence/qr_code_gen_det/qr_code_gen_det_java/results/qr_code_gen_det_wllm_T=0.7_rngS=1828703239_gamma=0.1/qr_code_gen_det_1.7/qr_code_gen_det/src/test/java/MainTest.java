import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with no arguments
        Main.main(new String[]{});
        // This test ensures that Main.main runs without exceptions
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testAsciiRendering() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "ASCII rendering should not be null");
        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 lines");
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length(), "Each line in ASCII rendering should have 21 characters");
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a data bit to introduce corruption
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix), "Matrix with corrupted data bit should not be valid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message should not be null");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell to introduce corruption
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should not be valid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message should not be null");
    }
}