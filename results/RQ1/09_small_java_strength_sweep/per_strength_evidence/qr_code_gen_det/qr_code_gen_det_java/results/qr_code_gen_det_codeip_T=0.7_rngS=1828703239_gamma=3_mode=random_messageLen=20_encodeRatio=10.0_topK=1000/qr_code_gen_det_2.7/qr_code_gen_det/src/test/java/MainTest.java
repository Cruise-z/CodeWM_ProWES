import org.junit.jupiter.api.Test;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainSmokeRun() {
        // This test checks that the main method runs without exceptions.
        Main.main(new String[]{});
        // Since the main method is deterministic and should not throw exceptions,
        // passing this test means the method executed successfully.
    }

    @Test
    void testRoundtripEncodeDetect() throws Exception {
        // This test checks the encode-to-detect roundtrip for a sample payload.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Render to ASCII for stability check
        String asciiRendering = Main.renderAscii(matrix);
        assertNotNull(asciiRendering, "ASCII rendering should not be null");
        assertEquals(21, asciiRendering.split("\n").length, "ASCII rendering should have 21 lines");

        // Validate the matrix
        assertTrue(Main.validate(matrix), "Encoded matrix should be valid");

        // Detect the payload from the matrix
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match original payload");
    }

    @Test
    void testDataBitCorruptionRejection() throws Exception {
        // This test checks that corrupting a data bit results in invalidation.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataOrder = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int bitToFlip = dataOrder.get(dataOrder.size() / 2); // Flip a bit in the middle

        matrix[bitToFlip[0]][bitToFlip[1]] = !matrix[bitToFlip[0]][bitToFlip[1]];

        // Validation should now fail
        assertFalse(Main.validate(matrix), "Matrix with flipped bit should be invalid");

        // Detection should now throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    void testFinderCorruptionRejection() throws Exception {
        // This test checks that corrupting a finder pattern results in invalidation.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the top-left finder pattern
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);

        // Flip a cell in the top-left finder
        matrix[1][1] = !matrix[1][1];

        // Validation should now fail
        assertFalse(Main.validate(matrix), "Matrix with corrupted finder should be invalid");

        // Detection should now throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }
}