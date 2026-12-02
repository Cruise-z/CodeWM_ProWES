
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload, "Detected payload does not match the original payload");
        assertEquals(21, renderedMatrix.split("\n").length, "Rendered matrix does not have 21 rows");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit to introduce corruption
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!ModuleMatrix.isReserved(y, x)) { // Ensure we don't corrupt reserved cells
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix), "Matrix validation should fail after data bit corruption");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                        "Detect payload should throw exception on corrupted matrix");
                    // Restore the bit to original state for next iteration
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the top-left finder pattern
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix), "Matrix validation should fail after finder pattern corruption");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                    "Detect payload should throw exception on corrupted matrix");
                // Restore the bit to original state for next iteration
                matrix[y][x] = !matrix[y][x];
            }
        }
    }
}