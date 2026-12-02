import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testSmokeRun() {
        // Run main to ensure it does not throw any exceptions
        Main.main(new String[]{});
    }

    @Test
    void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        String ascii = Main.renderAscii(matrix);
        assertTrue(ascii.matches("[#.]{21}(\n[#.]{21}){20}"));
        assertTrue(ascii.contains("HELLO"), "ASCII rendering should contain the original text");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Encoded matrix should be valid");

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Decoded payload should match the original");
    }

    @Test
    void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit
        boolean[][] corruptedMatrix = Arrays.stream(matrix).map(Arrays::clone).toArray(boolean[][]::new);
        int bitToFlip = 9; // Example bit position to flip
        int bitPosition = 0;
        for (int row = 0; row < corruptedMatrix.length; row++) {
            for (int col = 0; col < corruptedMatrix[row].length; col++) {
                if (!FinderPattern.quietZoneCells(row, col).isEmpty() || (row < 7 && col < 7) || (row < 7 && col >= 14) || (row >= 14 && col < 7)) {
                    continue;
                }
                if (bitPosition == bitToFlip) {
                    corruptedMatrix[row][col] = !corruptedMatrix[row][col];
                    break;
                }
                bitPosition++;
            }
            if (bitPosition > bitToFlip) {
                break;
            }
        }

        boolean isValid = Main.validate(corruptedMatrix);
        assertFalse(isValid, "Corrupted matrix should be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        }, "Decoding corrupted matrix should throw an IllegalArgumentException");
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }

    @Test
    void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one cell in the top-left finder pattern
        boolean[][] corruptedMatrix = Arrays.stream(matrix).map(Arrays::clone).toArray(boolean[][]::new);
        corruptedMatrix[1][1] = !corruptedMatrix[1][1];

        boolean isValid = Main.validate(corruptedMatrix);
        assertFalse(isValid, "Matrix with corrupted finder pattern should be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        }, "Decoding matrix with corrupted finder pattern should throw an IllegalArgumentException");
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }
}