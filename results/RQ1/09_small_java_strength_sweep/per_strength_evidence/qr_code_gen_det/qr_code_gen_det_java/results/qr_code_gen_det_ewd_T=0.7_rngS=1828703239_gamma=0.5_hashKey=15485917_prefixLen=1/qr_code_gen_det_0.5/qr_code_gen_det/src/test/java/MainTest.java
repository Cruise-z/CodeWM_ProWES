import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload, "Detected payload does not match the original payload");
        assertTrue(isValid, "Matrix validation failed");
        assertNotNull(asciiRender, "ASCII render is null");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit to introduce corruption
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after data bit corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message is null");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell to introduce corruption
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder pattern corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message is null");
    }
}