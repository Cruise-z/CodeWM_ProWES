
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Verify that Main.main() runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayloadRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Original payload must match detected payload in a roundtrip test");

        // Verify ASCII rendering for dimension and characters
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII must not be null");
        assertTrue(ascii.startsWith("########..."), "Rendered ASCII must start with top-left finder pattern");
        assertTrue(ascii.length() == 421, "Rendered ASCII must contain 421 characters, including 20 newlines for 21x21 matrix");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random data bit
        matrix[0][8] = !matrix[0][8];

        // Verify validation fails due to altered bit
        assertFalse(Main.validate(matrix), "Matrix with one flipped data bit must fail validation");

        // Verify decode throws exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Decode must throw exception with error message");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in a finder pattern
        matrix[0][6] = !matrix[0][6];

        // Verify validation fails due to altered finder pattern
        assertFalse(Main.validate(matrix), "Matrix with one altered finder pattern cell must fail validation");

        // Verify decode throws exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Decode must throw exception with error message");
    }
}