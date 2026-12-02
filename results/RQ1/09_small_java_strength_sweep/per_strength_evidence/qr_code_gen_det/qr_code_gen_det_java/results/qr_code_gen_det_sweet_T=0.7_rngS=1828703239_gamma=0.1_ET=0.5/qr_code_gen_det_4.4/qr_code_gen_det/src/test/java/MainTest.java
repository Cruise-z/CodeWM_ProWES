
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Verify that Main.main() runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayloadRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Original payload must match detected payload in a roundtrip test");

        // Verify the matrix is valid after encoding
        assertTrue(Main.validate(matrix), "Matrix must be valid after encoding valid payload");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Original matrix must be valid");

        // Flip one non-reserved data bit to introduce corruption
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        int corruptionIndex = 0; // Choose the first data cell as a sample
        while (moduleMatrix.isReserved(dataCells.get(corruptionIndex)[0], dataCells.get(corruptionIndex)[1])) {
            corruptionIndex++; // Find a non-reserved cell
        }
        int[] cellToCorrupt = dataCells.get(corruptionIndex);
        matrix[cellToCorrupt[0]][cellToCorrupt[1]] = !matrix[cellToCorrupt[0]][cellToCorrupt[1]]; // Flip the bit

        assertFalse(Main.validate(matrix), "Matrix must be invalid after data cell corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception.getMessage(), "Exception message must not be null on detectPayload from corrupted matrix");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Original matrix must be valid");

        // Alter a finder pattern cell to introduce corruption
        int corruptionRow = 4; // Inside the top-left finder pattern
        int corruptionCol = 4; // Inside the top-left finder pattern
        matrix[corruptionRow][corruptionCol] = !matrix[corruptionRow][corruptionCol]; // Flip the bit

        assertFalse(Main.validate(matrix), "Matrix must be invalid after finder pattern corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception.getMessage(), "Exception message must not be null on detectPayload from corrupted matrix");
    }
}