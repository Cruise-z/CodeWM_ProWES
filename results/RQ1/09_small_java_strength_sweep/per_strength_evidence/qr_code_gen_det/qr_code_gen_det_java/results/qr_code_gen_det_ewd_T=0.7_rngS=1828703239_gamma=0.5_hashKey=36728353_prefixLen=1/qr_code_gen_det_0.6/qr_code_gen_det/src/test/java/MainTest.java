import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Run the main method to ensure it executes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String rendered = Main.renderAscii(matrix);
        assertTrue(rendered.length() > 0, "Rendered ASCII should not be empty");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix should be valid");

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match the original");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a non-reserved data bit
        matrix[1][1] = !matrix[1][1];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix should be invalid after bit flip");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message should not be null");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix should be invalid after finder pattern alteration");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message should not be null");
    }
}