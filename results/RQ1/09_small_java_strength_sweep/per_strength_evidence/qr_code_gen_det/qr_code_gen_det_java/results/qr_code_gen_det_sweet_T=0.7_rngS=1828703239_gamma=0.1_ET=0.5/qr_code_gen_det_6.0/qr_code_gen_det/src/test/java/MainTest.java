
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain_SmokeRun() {
        // Invoke main method, which should run without exceptions
        Main.main(new String[0]);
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
        boolean[][] matrix = new boolean[21][21];
        for (int r = 0; r < 21; r++) {
            for (int c = 0; c < 21; c++) {
                matrix[r][c] = (r + c) % 2 == 0; // Example pattern for testing
            }
        }
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length); // 21 lines for 21x21 matrix
    }

    @Test
    public void testValidate_CorruptedDataBit() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a random data bit - choosing bit at matrix[0][0] for simplicity and consistency
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testValidate_CorruptedFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a random cell in a finder pattern - choosing center cell of top-left finder for simplicity and consistency
        matrix[3][3] = !matrix[3][3];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}