import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main completes without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        // This test checks the roundtrip encoding and decoding functionality.
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixture, detectedPayload);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        // This test flips a non-reserved data bit and expects validation to fail and detection to throw.
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Flip a non-reserved data bit
        for (int i = 8; i < 21; i++) {
            for (int j = 8; j < 21; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Flip it back to restore the original matrix state
                matrix[i][j] = !matrix[i][j];
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        // This test alters a finder pattern cell and expects validation to fail and detection to throw.
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}