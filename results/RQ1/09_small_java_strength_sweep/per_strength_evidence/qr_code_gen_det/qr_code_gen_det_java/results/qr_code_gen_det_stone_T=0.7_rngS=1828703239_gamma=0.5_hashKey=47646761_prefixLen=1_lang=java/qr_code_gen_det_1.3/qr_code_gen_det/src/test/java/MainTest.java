import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with no arguments
        Main.main(new String[]{});
        // This test checks that Main.main completes without exceptions
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload, "Encoded and decoded payloads must match");
        assertTrue(Main.validate(matrix), "Matrix must be valid after encoding");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix must be invalid after data corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding corrupted matrix must throw exception");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[3][3] = !matrix[3][3];

        assertFalse(Main.validate(matrix), "Matrix must be invalid after finder corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding matrix with corrupted finder must throw exception");
    }

    private boolean isReservedCell(int row, int col) {
        int fpSize = FinderPattern.SIZE;
        int qzSize = FinderPattern.QUIET_ZONE_SIZE;
        return (row < fpSize + qzSize && col < fpSize + qzSize) ||
               (row < fpSize + qzSize && col >= ModuleMatrix.MATRIX_SIZE - fpSize - qzSize) ||
               (row >= ModuleMatrix.MATRIX_SIZE - fpSize - qzSize && col < fpSize + qzSize);
    }
}