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

        // Render to ASCII and back to verify structure
        String asciiRendering = Main.renderAscii(matrix);
        Assertions.assertEquals(21, asciiRendering.split("\n").length);
        Assertions.assertTrue(asciiRendering.matches("[#.\\n]+"));

        // Validate the matrix
        Assertions.assertTrue(Main.validate(matrix));

        // Decode the matrix to retrieve the original payload
        String decodedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(payload, decodedPayload);
    }

    @Test
    void corruptionRejectionTest() {
        // This test flips a non-reserved data bit and expects validation to fail
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int bitToFlip = dataCells.get(0)[0] * ModuleMatrix.MATRIX_SIZE + dataCells.get(0)[1];
        moduleMatrix.writeBits(matrix, flipBit(moduleMatrix.readBits(matrix, dataCells.size()), bitToFlip));

        // Validation should now fail
        Assertions.assertFalse(Main.validate(matrix));

        // Detection should now throw an IllegalArgumentException
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    void finderCorruptionRejectionTest() {
        // This test alters a finder pattern cell and expects validation to fail
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        // Validation should now fail
        Assertions.assertFalse(Main.validate(matrix));

        // Detection should now throw an IllegalArgumentException
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    private boolean[] flipBit(boolean[] bits, int index) {
        // Flip the bit at the specified index
        boolean[] newBits = bits.clone();
        newBits[index] = !newBits[index];
        return newBits;
    }
}