import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class MainTest {

    @Test
    void smokeTest() {
        // This test checks that Main.main completes without throwing an exception
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            Assertions.fail("Main.main threw an unexpected exception: " + e.getMessage());
        }
    }

    @Test
    void roundTripTest() {
        // This test checks encodeToMatrix, renderAscii, validate, and detectPayload
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            Assertions.assertEquals(21, row.length);
        }

        String asciiRendering = Main.renderAscii(matrix);
        Assertions.assertTrue(asciiRendering.matches("[.#]{21}(\\n[.#]{21}){20}\\n"));

        boolean isValid = Main.validate(matrix);
        Assertions.assertTrue(isValid, "Matrix validation failed");

        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(payload, detectedPayload, "Detected payload does not match original payload");
    }

    @Test
    void corruptionRejectionTest() {
        // This test flips a non-reserved data bit and expects validate to return false
        // and detectPayload to throw IllegalArgumentException
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit (assuming the first bit is data)
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        if (!dataCells.isEmpty()) {
            int[] coordinate = dataCells.get(0);
            matrix[coordinate[0]][coordinate[1]] = !matrix[coordinate[0]][coordinate[1]];
        }

        boolean isValid = Main.validate(matrix);
        Assertions.assertFalse(isValid, "Matrix validation should have failed due to corruption");

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    void finderCorruptionRejectionTest() {
        // This test alters a finder pattern cell and expects validate to return false
        // and detectPayload to throw IllegalArgumentException
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        boolean isValid = Main.validate(matrix);
        Assertions.assertFalse(isValid, "Matrix validation should have failed due to finder corruption");

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }
}