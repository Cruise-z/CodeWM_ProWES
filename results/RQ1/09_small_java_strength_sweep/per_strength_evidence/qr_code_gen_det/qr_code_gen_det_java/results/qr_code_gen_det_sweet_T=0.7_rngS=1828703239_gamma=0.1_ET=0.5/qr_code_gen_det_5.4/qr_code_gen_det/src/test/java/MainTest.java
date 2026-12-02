
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain_SmokeRun() {
        // Invoke main method to ensure it runs without exceptions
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
        assertEquals(21, ascii.split("\n").length);
        ascii = ascii.replace("\n", "");
        assertEquals(441, ascii.length());
        ascii.chars().forEach(c -> assertTrue(c == '#' || c == '.'));
    }

    @Test
    public void testValidate_CorruptionRejection_DataCellFlip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip one data bit
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testValidate_CorruptionRejection_FinderPatternAlteration() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter one cell in a finder pattern
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}