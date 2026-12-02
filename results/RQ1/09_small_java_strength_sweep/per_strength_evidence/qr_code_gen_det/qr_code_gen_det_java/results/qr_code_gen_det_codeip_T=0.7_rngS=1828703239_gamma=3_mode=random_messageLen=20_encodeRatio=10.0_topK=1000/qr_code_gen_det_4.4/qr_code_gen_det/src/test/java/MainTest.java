// Import necessary classes
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

// Test class for the QR Code generator and detector
class MainTest {

    // Constants
    private static final String PAYLOAD_FIXTURE = "HELLO";
    private static final String RENDERED_MATRIX = 
        "#.............#####\n" +
        "#.......####.......\n" +
        "#.......#.........#\n" +
        "#.......#.........#\n" +
        "#.......#.........#\n" +
        "#####...#####.....#\n" +
        "#.....####........#\n" +
        "#..................\n" +
        "#..................\n" +
        "#..................\n" +
        "#####.........#####\n" +
        "#.....####...#####\n" +
        "#................#\n" +
        "#####.........#####\n" +
        "#.....####...#####\n" +
        "#................#\n" +
        "#................#\n" +
        "#................#\n" +
        "#.......####.......\n" +
        "#.......#.........#\n" +
        "#.......#####.....#\n";

    // Test for the main method to ensure it runs without exceptions
    @Test
    void testMainMethod() {
        Assertions.assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    // Test for encodeToMatrix and round-trip encoding and detecting payload
    @Test
    void testEncodeAndDetectPayload() {
        // Encode a payload into a matrix
        boolean[][] encodedMatrix = Main.encodeToMatrix(PAYLOAD_FIXTURE);

        // Render the matrix to check its structure
        String asciiRendering = Main.renderAscii(encodedMatrix);

        // Ensure rendering is as expected
        Assertions.assertEquals(RENDERED_MATRIX, asciiRendering, "ASCII rendering should match");

        // Validate that matrix is valid according to the rules defined
        Assertions.assertTrue(Main.validate(encodedMatrix), "Matrix validation should pass");

        // Decode the matrix back to the original payload and verify its correctness
        String decodedPayload = Main.detectPayload(encodedMatrix);

        // Check if the decoded data matches the original payload data
        Assertions.assertEquals(PAYLOAD_FIXTURE, decodedPayload, "Detected payload should match original payload");
    }

    // Corruption test case: flipping a bit
    @Test
    void testDataBitCorruptionRejection() {
        // Encode a payload into a matrix
        boolean[][] encodedMatrix = Main.encodeToMatrix(PAYLOAD_FIXTURE);

        // Flip a bit
        for (int i = 8; i <= 13; i++) { // Flipping bits within a non-finder area to avoid interference with finders or quiet zones
            for (int j = 8; j <= 13; j++) {
                encodedMatrix[i][j] = !encodedMatrix[i][j];

                // Validation and detection should now fail
                Assertions.assertFalse(Main.validate(encodedMatrix),
                        "Matrix validation should fail after corrupting data bit");

                Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
                    Main.detectPayload(encodedMatrix);
                });
                
                Assertions.assertEquals(exception.getMessage(), "Checksum does not match.", 
                        "DetectPayload should correctly identify invalid checksum");

                // Flip the bit back to restore matrix to its valid state
                encodedMatrix[i][j] = !encodedMatrix[i][j];

                // Ensure that after restoring the bit, matrix is valid again
                Assertions.assertTrue(Main.validate(encodedMatrix),
                        "Matrix validation should recover to being valid");
            }
        }
    }

    // Corruption test case: Alteration of a Finder Cell
    @Test
    void testFinderPatternCorruptionRejection() {
        // Encode a payload into a matrix
        boolean[][] encodedMatrix = Main.encodeToMatrix(PAYLOAD_FIXTURE);

        // Corrupt a Finder Cell
        for (int i = 0; i <= 7; i++) {   // Top Left Corner
            for (int j = 0; j <= 7; j++) {
                encodedMatrix[i][j] = !encodedMatrix[i][j];

                // Validation and detection should now fail
                Assertions.assertFalse(Main.validate(encodedMatrix),
                        "Matrix validation should fail after corrupting finder");

                Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
                    Main.detectPayload(encodedMatrix);
                });
                
                Assertions.assertEquals(exception.getMessage(), "Checksum does not match.", 
                        "DetectPayload should correctly identify invalid matrix");
                
                // Flip the bit back to restore matrix to its valid state
                encodedMatrix[i][j] = !encodedMatrix[i][j];

                // Ensure that after restoring the bit, matrix is valid again
                Assertions.assertTrue(Main.validate(encodedMatrix),
                        "Matrix validation should recover to being valid");
            }
        }
        
        // Repeat for other corners to demonstrate robustness
        for (int i = 0; i <= 7; i++) {   // Top Right Corner
            for (int j = encodedMatrix[i].length - 8; j <= encodedMatrix[i].length - 1; j++) {
                encodedMatrix[i][j] = !encodedMatrix[i][j];

                Assertions.assertFalse(Main.validate(encodedMatrix),
                        "Matrix validation should fail after corrupting finder");

                Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
                    Main.detectPayload(encodedMatrix);
                });
                
                Assertions.assertEquals(exception.getMessage(), "Checksum does not match.", 
                        "DetectPayload should correctly identify invalid matrix");
                
                encodedMatrix[i][j] = !encodedMatrix[i][j];

                Assertions.assertTrue(Main.validate(encodedMatrix),
                        "Matrix validation should recover to being valid");
            }
        }

        for (int i = encodedMatrix.length - 8; i <= encodedMatrix.length - 1; i++) {   // Bottom Left Corner
            for (int j = 0; j <= 7; j++) {
                encodedMatrix[i][j] = !encodedMatrix[i][j];

                Assertions.assertFalse(Main.validate(encodedMatrix),
                        "Matrix validation should fail after corrupting finder");

                Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
                    Main.detectPayload(encodedMatrix);
                });
                
                Assertions.assertEquals(exception.getMessage(), "Checksum does not match.", 
                        "DetectPayload should correctly identify invalid matrix");
                
                encodedMatrix[i][j] = !encodedMatrix[i][j];

                Assertions.assertTrue(Main.validate(encodedMatrix),
                        "Matrix validation should recover to being valid");
            }
        }
    }
}