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
    void dataBitCorruptionTest() {
        // This test flips a non-reserved data bit and asserts validation failure and detection exception.
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Flip a non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix(21);
        moduleMatrix.reserveFinderZones();
        moduleMatrix.placeFinderPatterns();
        moduleMatrix.reserveFinderZones(); // Ensure reserved cells are set
        moduleMatrix.reserveFinderZones();

        // Get data cell coordinates and flip a non-reserved cell
        List<int[]> dataCells = moduleMatrix.dataCellsOrder();
        Assertions.assertFalse(dataCells.isEmpty(), "Data cells list should not be empty.");

        int[] dataCell = dataCells.get(0);
        matrix[dataCell[0]][dataCell[1]] = !matrix[dataCell[0]][dataCell[1]];

        // Check if the matrix is still valid
        Assertions.assertFalse(Main.validate(matrix), "Matrix validation should fail after flipping a bit.");

        // Check if decoding throws an IllegalArgumentException
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    void finderPatternCorruptionTest() {
        // This test alters a finder pattern cell and asserts validation failure and detection exception.
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        // Check if the matrix is still valid
        Assertions.assertFalse(Main.validate(matrix), "Matrix validation should fail after altering a finder pattern cell.");

        // Check if decoding throws an IllegalArgumentException
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }
}