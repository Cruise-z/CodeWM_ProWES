import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test simply calls Main.main and ensures it doesn't throw exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        assertTrue(Main.validate(matrix), "Validation should succeed for generated matrix");

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(originalPayload, detectedPayload, "Detected payload should match original payload");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        assertTrue(Main.validate(matrix), "Validation should succeed for generated matrix");

        // Introduce corruption by flipping a single data bit
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(21);
        int[] corruptCell = dataOrder.get(10); // Choose an arbitrary data cell
        matrix[corruptCell[0]][corruptCell[1]] = !matrix[corruptCell[0]][corruptCell[1]];

        assertFalse(Main.validate(matrix), "Validation should fail after corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Checksum mismatch during decoding", exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        assertTrue(Main.validate(matrix), "Validation should succeed for generated matrix");

        // Introduce corruption by altering a single pixel in the top-left finder pattern
        int row = 2; // Example alteration within the finder pattern
        int col = 2;
        matrix[row][col] = !matrix[row][col];

        assertFalse(Main.validate(matrix), "Validation should fail after corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage());
    }
}