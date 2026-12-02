import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String asciiRender = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length, "Matrix height must be 21");
        for (boolean[] row : matrix) {
            assertEquals(21, row.length, "Matrix width must be 21");
        }
        assertTrue(valid, "Matrix must be valid after encoding");
        assertEquals(fixture, detectedPayload, "Decoded payload must match original");
    }

    @Test
    public void testDataCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip one data bit (avoiding reserved cells)
        for (int r = 0; r < 21; r++) {
            for (int c = 0; c < 21; c++) {
                if (!isReserved(r, c)) {
                    matrix[r][c] = !matrix[r][c];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix with flipped data bit must be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Decoding invalid matrix must throw exception");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Alter one finder pattern bit
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with altered finder pattern must be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Decoding invalid matrix must throw exception");
    }

    private boolean isReserved(int row, int col) {
        return (row <= 7 && col <= 7) || (row <= 7 && col >= 13) || (row >= 13 && col <= 7);
    }
}