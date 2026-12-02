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
        
        String asciiRender = Main.renderAscii(matrix);
        assertTrue(asciiRender.contains("HELLO"), "ASCII render should contain the original payload");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Generated matrix should be valid");

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Decoded payload should match the original");
    }

    @Test
    void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (choose a bit outside the reserved area)
        int bitPosition = 8 * 8 + 8; // After header and first byte of payload
        List<int[]> cells = ModuleMatrix.dataCellsOrder(21);
        int[] targetCell = cells.get(bitPosition);
        matrix[targetCell[0]][targetCell[1]] = !matrix[targetCell[0]][targetCell[1]];

        assertFalse(Main.validate(matrix), "Matrix should be invalidated after bit flip");

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.detectPayload(matrix),
                "Decoding corrupted matrix should throw IllegalArgumentException"
        );
        
        assertTrue(exception.getMessage().contains("Matrix is invalid"));
    }

    @Test
    void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Modify a single cell of the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix), "Matrix should be invalidated after finder pattern corruption");

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.detectPayload(matrix),
                "Decoding corrupted matrix should throw IllegalArgumentException"
        );

        assertTrue(exception.getMessage().contains("Matrix is invalid"));
    }

    // Helper method to print a matrix for debugging purposes
    private void printMatrix(boolean[][] matrix) {
        for (boolean[] row : matrix) {
            for (boolean cell : row) {
                System.out.print(cell ? '#' : '.');
            }
            System.out.println();
        }
    }
}