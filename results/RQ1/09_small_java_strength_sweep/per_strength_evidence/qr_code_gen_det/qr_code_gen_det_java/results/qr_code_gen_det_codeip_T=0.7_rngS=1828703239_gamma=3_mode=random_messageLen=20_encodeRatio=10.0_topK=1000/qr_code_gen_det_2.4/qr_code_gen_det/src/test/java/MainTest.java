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

        // Verify ASCII rendering stability
        String asciiRendering = Main.renderAscii(matrix);
        assertTrue(asciiRendering.matches("[.#]{21}(\\n[.#]{21}){20}\\n"), "ASCII rendering should have 21 lines of 21 characters each");
    }

    @Test
    void testDataCellCorruptionRejection() {
        // Corrupt a non-reserved data cell
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Find a non-reserved cell to corrupt
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int[] corruptCell = dataCells.get(dataCells.size() / 2); // Pick a middle cell
        matrix[corruptCell[0]][corruptCell[1]] = !matrix[corruptCell[0]][corruptCell[1]]; // Flip the bit

        // Validation should fail
        assertFalse(Main.validate(matrix), "Matrix validation should fail after corrupting a data cell");

        // Detection should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detection should fail after corrupting a data cell");
    }

    @Test
    void testFinderPatternCorruptionRejection() {
        // Corrupt a finder pattern cell
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a cell within a finder pattern (top-left)
        matrix[2][2] = !matrix[2][2]; // Flip the inner white core of the top-left finder pattern

        // Validation should fail
        assertFalse(Main.validate(matrix), "Matrix validation should fail after corrupting a finder pattern");

        // Detection should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detection should fail after corrupting a finder pattern");
    }
}