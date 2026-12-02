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
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertTrue(isValid, "Matrix should be valid");
        assertEquals(payload, detectedPayload, "Detected payload should match the original");
        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 rows");
        asciiLinesLengthCheck(ascii, 21, 21); // Check that each line has 21 characters
    }

    @Test
    void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit
        List<int[]> dataCells = ModuleMatrix.dataCellsOrder(21);
        int bitToFlipIndex = dataCells.get(0)[0] * 21 + dataCells.get(0)[1];
        boolean[] bits = new boolean[ModuleMatrix.dataCellsOrder(21).size()];
        for (int i = 0; i < bits.length; i++) {
            int[] pos = dataCells.get(i);
            bits[i] = matrix[pos[0]][pos[1]];
        }
        bits[bitToFlipIndex] = !bits[bitToFlipIndex];

        boolean[][] corruptedMatrix = new boolean[21][21];
        ModuleMatrix.reserveFinderZones(corruptedMatrix);
        ModuleMatrix.placeFinderPatterns(corruptedMatrix);
        ModuleMatrix.writeBits(corruptedMatrix, bits);

        assertFalse(Main.validate(corruptedMatrix), "Corrupted matrix should be invalid");

        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.detectPayload(corruptedMatrix),
            "Should throw IllegalArgumentException for corrupted matrix"
        );

        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }

    @Test
    void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one cell in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder should be invalid");

        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.detectPayload(matrix),
            "Should throw IllegalArgumentException for matrix with corrupted finder"
        );

        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }

    private void asciiLinesLengthCheck(String ascii, int expectedRowCount, int expectedRowLength) {
        String[] lines = ascii.split("\n");
        assertEquals(expectedRowCount, lines.length, "Unexpected number of ASCII lines");
        for (String line : lines) {
            assertEquals(expectedRowLength, line.length(), "Unexpected line length in ASCII rendering");
        }
    }
}