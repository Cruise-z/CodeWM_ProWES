import org.junit.jupiter.api.Test;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainSmokeRun() {
        // This test ensures that the main method runs without exceptions or side effects
        Main.main(new String[]{});
        // Since the main method is deterministic and does not have any I/O, we just call it and expect no errors.
    }

    @Test
    void testEncodeToMatrixAndDetectPayloadRoundtrip() {
        // Test a roundtrip encode and decode to ensure correctness
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    void testAsciiRenderingStability() {
        // Test ASCII rendering stability for a given input
        String payload = "WORLD";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(21, asciiRendering.split("\n").length); // 21 lines for a 21x21 matrix
        for (String line : asciiRendering.split("\n")) {
            assertEquals(21, line.length()); // Each line has 21 characters
        }
    }

    @Test
    void testDataBitCorruptionRejection() {
        // Flip a non-reserved data bit and expect validation to fail and detection to throw
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Find a non-reserved cell to corrupt
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!ModuleMatrix.isReserved(i, j)) {
                    matrix[i][j] = !matrix[i][j]; // Flip the bit
                    assertFalse(Main.validate(matrix));
                    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                        Main.detectPayload(matrix);
                    });
                    assertEquals("Invalid matrix.", exception.getMessage());
                    // Flip it back to restore the matrix for the next iteration
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    void testFinderPatternCorruptionRejection() {
        // Alter a finder pattern cell and expect validation to fail and detection to throw
        String payload = "QR";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the top-left finder pattern
        for (int i = 0; i < FinderPattern.PATTERN_SIZE; i++) {
            for (int j = 0; j < FinderPattern.PATTERN_SIZE; j++) {
                matrix[i][j] = !matrix[i][j]; // Flip the bit
                assertFalse(Main.validate(matrix));
                Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                    Main.detectPayload(matrix);
                });
                assertEquals("Invalid matrix.", exception.getMessage());
                // Flip it back to restore the matrix for the next iteration
                matrix[i][j] = !matrix[i][j];
            }
        }
    }
}