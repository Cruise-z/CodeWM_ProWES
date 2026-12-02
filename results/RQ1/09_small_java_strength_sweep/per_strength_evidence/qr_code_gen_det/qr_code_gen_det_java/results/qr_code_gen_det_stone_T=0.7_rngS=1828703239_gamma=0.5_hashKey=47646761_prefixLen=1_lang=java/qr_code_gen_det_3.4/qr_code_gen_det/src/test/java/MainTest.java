import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main completes without exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String decodedPayload = Main.detectPayload(matrix);

        assertEquals(420, ascii.length(), "ASCII rendering should have 21 lines, each line ending with newline character");
        assertTrue(isValid, "Matrix should be valid after encoding");
        assertEquals(payload, decodedPayload, "Decoded payload should match the original");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix), "Matrix with flipped data bit should be invalid");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding invalid matrix should throw an exception");
                    
                    // Flip the bit back to original
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a cell in the top-left finder pattern
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix), "Matrix with flipped finder pattern bit should be invalid");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding invalid matrix should throw an exception");

                // Flip the bit back to original
                matrix[i][j] = !matrix[i][j];
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 7 && col < 7) ||  // Top left
               (row < 7 && col > 13) || // Top right
               (row > 13 && col < 7) || // Bottom left
               (Math.abs(row - 10) <= 1 && Math.abs(col - 10) <= 1);  // Timing pattern
    }
}