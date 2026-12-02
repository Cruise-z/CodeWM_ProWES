import org.junit.jupiter.api.Test;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainSmokeRun() {
        // This test ensures that the main method runs without exceptions or side effects
        Main.main(new String[]{});
        // Since the main method is deterministic and does not perform any I/O, we only need to verify it runs without errors
    }

    @Test
    void testEncodeDetectRoundtrip() {
        // Test roundtrip encoding and detection
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match original payload");

        // Verify the matrix is valid
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding");
    }

    @Test
    void testDataBitCorruptionRejection() {
        // Test corruption rejection by flipping a data bit
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(matrix.length);
        if (!dataCells.isEmpty()) {
            int[] cellToFlip = dataCells.get(dataCells.size() / 2); // Flip the middle bit
            matrix[cellToFlip[0]][cellToFlip[1]] = !matrix[cellToFlip[0]][cellToFlip[1]];

            assertFalse(Main.validate(matrix), "Matrix should be invalid after corrupting a data bit");

            // Attempt to detect payload should throw IllegalArgumentException
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Main.detectPayload(matrix);
            });
            assertEquals("Invalid matrix", exception.getMessage(), "Expected message when matrix is invalid");
        }
    }

    @Test
    void testFinderPatternCorruptionRejection() {
        // Test corruption rejection by altering a finder pattern cell
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after corrupting a finder pattern");

        // Attempt to detect payload should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Expected message when matrix is invalid");
    }
}