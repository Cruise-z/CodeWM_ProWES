import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class MainTest {

    @Test
    void smokeTest() {
        // This test checks that Main.main completes normally without exceptions.
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            Assertions.fail("Main.main should not throw any exceptions.", e);
        }
    }

    @Test
    void roundTripTest() {
        // This test encodes a payload, decodes it back, and asserts equality.
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        Assertions.assertTrue(Main.validate(matrix), "Matrix validation should pass.");
        String decodedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(originalPayload, decodedPayload, "Decoded payload should match original.");
    }

    @Test
    void dataCorruptionTest() {
        // This test flips a data bit, asserts validation failure, and expects decoding to throw.
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        Assertions.assertTrue(Main.validate(matrix), "Matrix validation should initially pass.");

        // Flip a non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix(21);
        moduleMatrix.reserveFinderZones();
        moduleMatrix.placeFinderPatterns();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder();
        int[] cellToFlip = dataCells.get(0); // Flip the first data cell
        matrix[cellToFlip[0]][cellToFlip[1]] = !matrix[cellToFlip[0]][cellToFlip[1]];

        Assertions.assertFalse(Main.validate(matrix), "Matrix validation should fail after corruption.");
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Detection should throw IllegalArgumentException after corruption.");
    }

    @Test
    void finderCorruptionTest() {
        // This test alters a finder pattern cell, asserts validation failure, and expects decoding to throw.
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        Assertions.assertTrue(Main.validate(matrix), "Matrix validation should initially pass.");

        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        Assertions.assertFalse(Main.validate(matrix), "Matrix validation should fail after corruption.");
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Detection should throw IllegalArgumentException after corruption.");
    }
}