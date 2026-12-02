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
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detected = Main.detectPayload(matrix);

        assertEquals(21, ascii.split("\n").length, "Invalid ASCII rendering");
        assertTrue(isValid, "Matrix validation failed");
        assertEquals(payload, detected, "Payload detection failed");
    }

    @Test
    public void testCorruptionRejectionDataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix), "Matrix validation should fail after data cell corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Incorrect exception message for data cell corruption");
    }

    @Test
    public void testCorruptionRejectionFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix validation should fail after finder pattern corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Incorrect exception message for finder pattern corruption");
    }
}