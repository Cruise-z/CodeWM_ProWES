
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain_SmokeRun() {
        // Invoke the main method, which should run without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload_Roundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testRenderAscii() {
        String payload = "A";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length);
        assertTrue(ascii.startsWith("#.....#####"));
    }

    @Test
    public void testValidate_CorruptedDataBit() {
        String payload = "A";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a random data bit
        matrix[0][8] = !matrix[0][8];
        assertFalse(Main.validate(matrix));
    }

    @Test
    public void testValidate_CorruptedFinderPattern() {
        String payload = "A";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern bit
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix));
    }

    @Test
    public void testDetectPayload_ExceptionOnInvalidMatrix() {
        boolean[][] invalidMatrix = new boolean[21][21];
        // An empty matrix should result in exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(invalidMatrix);
        });
        assertNotNull(exception.getMessage());
    }
}