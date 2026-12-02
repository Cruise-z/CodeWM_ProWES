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
    void testRoundtripEncodeDetect() {
        // This test checks the encodeToMatrix, detectPayload, validate, and renderAscii methods for correctness
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Verify ASCII rendering stability and dimensions
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(21, asciiRendering.split("\n").length);
        assertTrue(asciiRendering.matches("[.#]*"));

        // Verify validation
        assertTrue(Main.validate(matrix));

        // Verify payload detection
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testDataCellCorruptionRejection() {
        // This test checks that flipping a data bit results in validation failure and an exception during detection
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int[] dataCell = dataCells.get(0); // Choose the first data cell
        matrix[dataCell[0]][dataCell[1]] = !matrix[dataCell[0]][dataCell[1]];

        // Verify validation failure
        assertFalse(Main.validate(matrix));

        // Verify detection throws exception
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    void testFinderPatternCorruptionRejection() {
        // This test checks that altering a finder pattern cell results in validation failure and an exception during detection
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        // Verify validation failure
        assertFalse(Main.validate(matrix));

        // Verify detection throws exception
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }
}