import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class MainTest {

    @Test
    void smokeTest() {
        // This test checks that Main.main completes normally without exceptions.
        Assertions.assertDoesNotThrow(() -> {
            Main.main(new String[0]);
        });
    }

    @Test
    void roundTripTest() {
        // This test checks encodeToMatrix, renderAscii, validate, and detectPayload.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Check ASCII rendering stability
        String asciiRendering = Main.renderAscii(matrix);
        Assertions.assertTrue(asciiRendering.matches("[.#]{21}(\\n[.#]{21}){20}\\n"));

        // Check matrix validation
        Assertions.assertTrue(Main.validate(matrix));

        // Check payload detection
        String decodedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(payload, decodedPayload);
    }

    @Test
    void corruptionRejectionTestDataCell() {
        // This test checks for the rejection of a flipped data bit.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix(21);
        moduleMatrix.setMatrix(matrix);
        List<int[]> dataCoordinates = moduleMatrix.dataCellsOrder();

        // Ensure there's at least one data cell
        Assertions.assertTrue(dataCoordinates.size() > 0);

        // Flip the bit
        int row = dataCoordinates.get(0)[0];
        int col = dataCoordinates.get(0)[1];
        matrix[row][col] = !matrix[row][col];

        // Check matrix validation after corruption
        Assertions.assertFalse(Main.validate(matrix));

        // Check payload detection throws exception
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    void corruptionRejectionTestFinderPattern() {
        // This test checks for the rejection of a flipped finder pattern cell.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a cell in the top-left finder pattern
        ModuleMatrix moduleMatrix = new ModuleMatrix(21);
        moduleMatrix.setMatrix(matrix);
        moduleMatrix.reserveFinderZones();
        moduleMatrix.placeFinderPatterns();

        // Flip the bit
        matrix[0][0] = !matrix[0][0];

        // Check matrix validation after corruption
        Assertions.assertFalse(Main.validate(matrix));

        // Check payload detection throws exception
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }
}