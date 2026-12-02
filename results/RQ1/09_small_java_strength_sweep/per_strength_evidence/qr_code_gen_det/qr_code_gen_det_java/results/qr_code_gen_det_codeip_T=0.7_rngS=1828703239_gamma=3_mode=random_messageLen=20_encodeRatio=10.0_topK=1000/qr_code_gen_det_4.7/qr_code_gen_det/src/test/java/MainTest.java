
import org.junit.jupiter.api.Test;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // Constants
    private static final String PAYLOAD_FIXTURE = "HELLO";
    private static final boolean[][] ENCODED_MATRIX = {
        {false, false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true },
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false},
        {false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false, true , false}
    };

    // Helper function to flip a bit in a matrix for testing
    private static boolean[][] flipBitInMatrix(boolean[][] matrix, int row, int col) {
        boolean[][] alteredMatrix = new boolean[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                alteredMatrix[i][j] = matrix[i][j];
            }
        }
        alteredMatrix[row][col] = !alteredMatrix[row][col];
        return alteredMatrix;
    }

    // Helper function to corrupt the finder patterns
    private static boolean[][] corruptFinderPattern(boolean[][] matrix, int rowOffset, int colOffset) {
        for (int y = 0; y < FinderPattern.FINDER_PATTERN.length; y++) {
            for (int x = 0; x < FinderPattern.FINDER_PATTERN[y].length; x++) {
                matrix[rowOffset + y][colOffset + x] = !matrix[rowOffset + y][colOffset + x];
            }
        }
        return matrix;
    }

    // Test case: Smoke: Run the main method and verify it returns successfully.
    @Test
    void smokeTest() throws Exception {
        Main.main(new String[0]);
    }

    // Test case: Encoding, rendering, validation, and detection should work correctly round-trip
    @Test
    void roundTripTest() throws Exception {
        // Encode a payload into a matrix.
        boolean[][] encodedMatrix = Main.encodeToMatrix(PAYLOAD_FIXTURE);

        // Render matrix to an Ascii string for verification purposes.
        String asciiRepresentation = Main.renderAscii(encodedMatrix);

        // Verify that matrix has correct dimensions and is valid.
        assertTrue(Main.validate(encodedMatrix));

        // Decode matrix back to the original payload and verify.
        assertEquals(PAYLOAD_FIXTURE, Main.detectPayload(encodedMatrix));

        // Verify that ASCII rendering dimensions and characters.
        assertEquals(Main.MATRIX_SIZE, asciiRepresentation.split("\n").length);
        for (String line : asciiRepresentation.split("\n")) assertEquals(Main.MATRIX_SIZE, line.toCharArray().length);
    }

    // Corrupt a non-finder reserved cell in the matrix, then validate and detection should fail
    @Test
    void dataBitCorruptionTest() throws Exception {
        // Encode a payload into a matrix.
        boolean[][] encodedMatrix = Main.encodeToMatrix(PAYLOAD_FIXTURE);

        // Flip the bit (5,3).
        boolean[][] corruptedMatrix = flipBitInMatrix(encodedMatrix, 5, 3);

        // Verify that validation rejects matrix.
        assertFalse(Main.validate(corruptedMatrix));

        // Verify that decoding throws an IllegalArgumentException.
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        });
    }

    // Corrupt a cell in any of the three finder patterns and verify validation should fail
    @Test
    void finderPatternCorruptionTest() throws Exception {
        // Encode a payload into a matrix.
        boolean[][] encodedMatrix = Main.encodeToMatrix(PAYLOAD_FIXTURE);

        // Corrupt the corner Finder Pattern.
        boolean[][] corruptedFinderPatternMatrixTL = Arrays.copyOf(ENCODED_MATRIX, ENCODED_MATRIX.length);
        corruptFinderPattern(corruptedFinderPatternMatrixTL, 0, 0);

        // Verify that validation rejects matrix.
        assertFalse(Main.validate(corruptedFinderPatternMatrixTL));

        // Verify that decoding throws an IllegalArgumentException.
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedFinderPatternMatrixTL);
        });
    }
}