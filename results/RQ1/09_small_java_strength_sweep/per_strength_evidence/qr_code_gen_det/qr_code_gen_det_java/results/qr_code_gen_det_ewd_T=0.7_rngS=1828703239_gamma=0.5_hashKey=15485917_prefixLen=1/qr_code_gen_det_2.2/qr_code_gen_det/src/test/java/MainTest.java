import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTripEncodeDetect() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixture, detectedPayload);

        String asciiRender = Main.renderAscii(matrix);
        assertNotNull(asciiRender);
        assertEquals(21, asciiRender.split("\n").length);
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        assertTrue(Main.validate(matrix));

        // Flip a non-reserved data bit
        matrix[1][1] = !matrix[1][1];
        assertFalse(Main.validate(matrix));
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        assertTrue(Main.validate(matrix));

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix));
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}