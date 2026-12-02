import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test simply calls Main.main to ensure it runs without exceptions.
        Main.main(new String[]{});
        assertTrue(true, "Main.main() should run without throwing any exceptions.");
    }

    @Test
    public void testRoundtripEncodingDecoding() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        String asciiRendering = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length, "Matrix height should be 21.");
        assertEquals(21, matrix[0].length, "Matrix width should be 21.");
        assertEquals(433, asciiRendering.length(), "ASCII rendering should be 433 characters long (21 lines of 21 characters each plus newlines).");
        assertTrue(isValid, "Matrix should be valid after encoding and placing the payload.");
        assertEquals(originalPayload, detectedPayload, "Detected payload should match the original payload.");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupt the matrix by flipping a single data bit
        int rowToFlip = 1;
        int colToFlip = 1;
        while (ModuleMatrix.isReserved(rowToFlip, colToFlip)) {
            rowToFlip = (rowToFlip + 1) % 21;
            colToFlip = (colToFlip + 1) % 21;
        }
        matrix[rowToFlip][colToFlip] = !matrix[rowToFlip][colToFlip];

        assertFalse(Main.validate(matrix), "Corrupted matrix should be invalid.");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupt the finder pattern by flipping a single bit
        int rowToFlip = 0;
        int colToFlip = 0;
        int[][] corners = { {0, 0}, {0, 14}, {14, 0} };
        for (int[] corner : corners) {
            rowToFlip = corner[0];
            colToFlip = corner[1];
            while (ModuleMatrix.isReserved(rowToFlip, colToFlip)) {
                rowToFlip = (rowToFlip + 1) % 7;
                colToFlip = (colToFlip + 1) % 7;
            }
            matrix[rowToFlip + corner[0]][colToFlip + corner[1]] = !matrix[rowToFlip + corner[0]][colToFlip + corner[1]];
            break;  // We corrupt just one finder pattern for the test
        }

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid.");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }
}