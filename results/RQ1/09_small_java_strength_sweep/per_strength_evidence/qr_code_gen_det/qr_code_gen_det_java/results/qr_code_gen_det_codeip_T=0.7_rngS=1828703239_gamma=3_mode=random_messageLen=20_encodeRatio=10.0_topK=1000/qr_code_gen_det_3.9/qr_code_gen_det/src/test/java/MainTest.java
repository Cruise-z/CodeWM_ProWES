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
        // This test encodes a payload, renders its ASCII representation, validates it, and decodes it back to the original payload.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Render to ASCII for stability check
        String asciiRendering = Main.renderAscii(matrix);
        Assertions.assertEquals(21, asciiRendering.lines().count(), "ASCII rendering should have 21 lines");
        asciiRendering.lines().forEach(line -> {
            Assertions.assertEquals(21, line.chars().count(), "Each line of ASCII rendering should have 21 characters");
            line.chars().forEach(ch -> {
                Assertions.assertTrue(ch == '.' || ch == '#', "ASCII rendering should only contain '.' and '#'");
            });
        });

        // Validate the matrix
        Assertions.assertTrue(Main.validate(matrix), "Encoded matrix should be valid");

        // Decode the matrix back to payload
        String decodedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(payload, decodedPayload, "Decoded payload should match original payload");
    }

    @Test
    void dataBitCorruptionTest() {
        // This test flips a non-reserved data bit, then checks that validation fails and detection throws an IllegalArgumentException.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit (assuming we know the exact position here)
        for (int y = 8; y < Main.ModuleMatrix.MODULE_SIZE; y++) {
            for (int x = 8; x < Main.ModuleMatrix.MODULE_SIZE; x++) {
                if (!isFinderPatternReserved(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        // Validation should fail
        Assertions.assertFalse(Main.validate(matrix), "Matrix with flipped bit should not be valid");

        // Detection should throw IllegalArgumentException
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    void finderPatternCorruptionTest() {
        // This test alters a cell in a finder pattern, then checks that validation fails and detection throws an IllegalArgumentException.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        for (int y = 0; y < Main.FinderPattern.FINDER_PATTERN.length; y++) {
            for (int x = 0; x < Main.FinderPattern.FINDER_PATTERN[y].length; x++) {
                matrix[y][x] = !matrix[y][x];
                break;
            }
        }

        // Validation should fail
        Assertions.assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should not be valid");

        // Detection should throw IllegalArgumentException
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    private boolean isFinderPatternReserved(int row, int col) {
        // Check if the cell is part of a reserved zone for any finder patterns
        return (row >= 0 && row <= 6 && col >= 0 && col <= 6) ||
               (row >= 0 && row <= 6 && col >= (Main.ModuleMatrix.MODULE_SIZE - 7) && col <= (Main.ModuleMatrix.MODULE_SIZE - 1)) ||
               (row >= (Main.ModuleMatrix.MODULE_SIZE - 7) && row <= (Main.ModuleMatrix.MODULE_SIZE - 1) && col >= 0 && col <= 6);
    }
}