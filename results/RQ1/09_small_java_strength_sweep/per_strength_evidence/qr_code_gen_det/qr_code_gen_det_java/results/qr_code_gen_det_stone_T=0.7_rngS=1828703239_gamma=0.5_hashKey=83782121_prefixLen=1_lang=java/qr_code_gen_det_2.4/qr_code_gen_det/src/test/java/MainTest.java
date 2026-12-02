import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testCorruptionRejectionDataBit() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Flip a data bit (assuming we know where a data bit is)
        matrix[1][1] = !matrix[1][1];
        assertFalse(Main.validate(matrix));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testCorruptionRejectionFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Alter a finder pattern cell
        matrix[2][2] = !matrix[2][2];
        assertFalse(Main.validate(matrix));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }
}