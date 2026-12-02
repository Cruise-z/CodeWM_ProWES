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
        Assertions.assertTrue(asciiRendering.matches("[#.\\n]+")); // Ensure only valid characters

        // Check matrix validation
        Assertions.assertTrue(Main.validate(matrix));

        // Check payload detection
        String decodedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(payload, decodedPayload);
    }

    @Test
    void dataCorruptionTest() {
        // This test checks for detection of a flipped bit within a non-reserved cell.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit (avoid flipping reserved cells)
        for (int i = 8; i < Main.ModuleMatrix.MATRIX_SIZE * Main.ModuleMatrix.MATRIX_SIZE; i++) {
            int row = i / Main.ModuleMatrix.MATRIX_SIZE;
            int col = i % Main.ModuleMatrix.MATRIX_SIZE;
            if (row != 0 || col != 0) { // Avoid flipping finder patterns
                matrix[row][col] = !matrix[row][col];
                break;
            }
        }

        // Check matrix validation after corruption
        Assertions.assertFalse(Main.validate(matrix));

        // Check payload detection throws exception
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    void finderCorruptionTest() {
        // This test checks for detection of a flipped bit within a finder pattern.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one bit within a finder pattern (top-left corner)
        matrix[1][1] = !matrix[1][1];

        // Check matrix validation after corruption
        Assertions.assertFalse(Main.validate(matrix));

        // Check payload detection throws exception
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }
}