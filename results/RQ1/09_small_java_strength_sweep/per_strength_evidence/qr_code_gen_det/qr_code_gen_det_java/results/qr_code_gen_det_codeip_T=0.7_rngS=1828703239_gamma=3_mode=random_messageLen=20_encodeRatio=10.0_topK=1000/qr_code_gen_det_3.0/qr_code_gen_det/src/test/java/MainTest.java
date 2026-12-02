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
        Assertions.assertTrue(Main.validate(matrix));
        Assertions.assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    void dataBitCorruptionTest() {
        // This test flips a bit and expects validate to return false and detectPayload to throw
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved bit
        for (int y = 7; y < Main.ModuleMatrix.MATRIX_SIZE; y++) {
            for (int x = 7; x < Main.ModuleMatrix.MATRIX_SIZE; x++) {
                if (!new Main.ModuleMatrix().isReserved(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    void finderPatternCorruptionTest() {
        // This test alters a finder pattern cell and expects validate to return false and detectPayload to throw
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}