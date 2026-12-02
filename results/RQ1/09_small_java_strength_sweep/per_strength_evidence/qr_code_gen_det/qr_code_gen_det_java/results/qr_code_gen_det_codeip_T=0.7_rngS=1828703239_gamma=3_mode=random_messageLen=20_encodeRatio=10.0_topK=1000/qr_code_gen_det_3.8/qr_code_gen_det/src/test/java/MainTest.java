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
        // This test checks encodeToMatrix, renderAscii, validate, and detectPayload with a sample payload.
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        Assertions.assertTrue(Main.validate(matrix));
        String decodedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(originalPayload, decodedPayload);
    }

    @Test
    void corruptionRejectionTest() {
        // This test flips a non-reserved data bit and expects validate to return false and detectPayload to throw.
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Flip a non-reserved data bit (for example, at position (8, 8)).
        matrix[8][8] = !matrix[8][8];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    void finderCorruptionRejectionTest() {
        // This test alters a cell in a finder pattern and expects validate to return false and detectPayload to throw.
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Alter a cell in the top-left finder pattern (for example, at position (3, 3)).
        matrix[3][3] = !matrix[3][3];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }
}