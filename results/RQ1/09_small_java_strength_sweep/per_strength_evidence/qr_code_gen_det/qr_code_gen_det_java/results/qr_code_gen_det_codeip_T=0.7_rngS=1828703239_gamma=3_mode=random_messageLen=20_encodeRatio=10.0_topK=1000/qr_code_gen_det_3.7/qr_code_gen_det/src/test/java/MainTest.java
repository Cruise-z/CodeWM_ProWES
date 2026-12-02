import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class MainTest {

    @Test
    void smokeTest() {
        // This test checks that Main.main completes normally without throwing exceptions.
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            Assertions.fail("Main.main threw an exception unexpectedly.", e);
        }
    }

    @Test
    void roundTripTest() {
        // This test encodes a payload, renders its ASCII representation, validates it, and decodes it back to the original payload.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Render to ASCII for stability check
        String asciiRendering = Main.renderAscii(matrix);
        Assertions.assertEquals(21, asciiRendering.lines().count(), "ASCII rendering should have 21 lines");
        asciiRendering.lines().forEach(line -> {
            Assertions.assertTrue(line.matches("[#.]*"), "ASCII rendering should only contain '#' and '.' characters");
            Assertions.assertEquals(21, line.length(), "Each line of ASCII rendering should have 21 characters");
        });

        // Validation check
        Assertions.assertTrue(Main.validate(matrix), "Encoded matrix should be valid");

        // Detection and Decode check
        String decodedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(payload, decodedPayload, "Detected payload should match original payload");
    }

    @Test
    void corruptionRejectionTest() {
        // This test flips one data bit and expects validation to fail and detection to throw IllegalArgumentException.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit (for simplicity, we know the exact position here)
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCellsOrder = moduleMatrix.dataCellsOrder(ModuleMatrix.MODULE_SIZE);
        if (!dataCellsOrder.isEmpty()) {
            int[] coordinate = dataCellsOrder.get(dataCellsOrder.size() / 2); // Pick a middle data cell
            matrix[coordinate[0]][coordinate[1]] = !matrix[coordinate[0]][coordinate[1]];
        }

        // Validation check after corruption
        Assertions.assertFalse(Main.validate(matrix), "Encoded matrix with flipped bit should NOT be valid");

        // Detection and Decode check after corruption
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Detecting payload from corrupted matrix should throw IllegalArgumentException");
    }

    @Test
    void finderCorruptionRejectionTest() {
        // This test alters a cell in a finder pattern and expects validation to fail and detection to throw IllegalArgumentException.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        FinderPattern finderPattern = new FinderPattern();
        List<int[]> quietZoneCells = finderPattern.quietZoneCells(0, 0);
        if (!quietZoneCells.isEmpty()) {
            int[] coordinate = quietZoneCells.get(0); // Pick a cell in the quiet zone
            matrix[coordinate[0]][coordinate[1]] = !matrix[coordinate[0]][coordinate[1]];
        }

        // Validation check after alteration
        Assertions.assertFalse(Main.validate(matrix), "Encoded matrix with altered finder pattern should NOT be valid");

        // Detection and Decode check after alteration
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Detecting payload from corrupted finder pattern should throw IllegalArgumentException");
    }
}