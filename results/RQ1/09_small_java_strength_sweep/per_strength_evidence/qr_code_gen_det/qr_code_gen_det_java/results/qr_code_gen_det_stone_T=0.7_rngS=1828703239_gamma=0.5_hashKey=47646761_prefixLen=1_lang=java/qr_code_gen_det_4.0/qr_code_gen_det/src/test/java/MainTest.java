import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Run the main method to ensure it completes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertNotNull(matrix);
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21 * 22, ascii.length()); // 21 lines with newline characters

        assertTrue(Main.validate(matrix));

        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertNotNull(matrix);
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Corrupt a single data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!(i < 7 && (j < 7 || j > 13))
                    && !(i > 13 && (j < 7))
                    && !((i == 6 || i == 7 || i == 8) && (j == 6 || j == 7 || j == 8))) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Flip the bit back to original state
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertNotNull(matrix);
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Corrupt the top-left finder pattern
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Flip the bit back to original state
                matrix[i][j] = !matrix[i][j];
            }
        }
    }
}