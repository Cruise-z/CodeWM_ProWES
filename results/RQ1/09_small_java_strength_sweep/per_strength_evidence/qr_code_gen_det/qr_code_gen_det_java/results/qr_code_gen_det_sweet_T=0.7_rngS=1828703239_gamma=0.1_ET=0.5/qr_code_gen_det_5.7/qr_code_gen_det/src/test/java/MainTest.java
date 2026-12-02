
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
    public void testRenderAscii_DimensionsAndCharacters() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length); // 21 lines for 21x21 matrix
        ascii = ascii.trim();
        long actualCharacterCount = ascii.chars().filter(ch -> ch == '#' || ch == '.').count();
        assertEquals(21 * 21, actualCharacterCount); // 441 characters, including newlines
    }

    @Test
    public void testValidate_CorruptedDataBitRejects() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a random non-reserved cell
        matrix[0][0] = !matrix[0][0]; // 0,0 is outside the reserved quiet zones or data cells so safe to flip
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testValidate_CorruptedFinderPatternRejects() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a random cell in a finder pattern
        matrix[0][0] = !matrix[0][0]; // 0,0 is part of the top-left finder pattern
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}