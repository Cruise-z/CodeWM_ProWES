import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test simply calls the main method to ensure it runs without exceptions
        Main.main(new String[]{});
        assertTrue(true, "Main method should run without exceptions");
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Validate the matrix
        assertTrue(Main.validate(matrix), "Matrix validation should pass");

        // Render to ASCII for stability
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII should have 21 rows");

        // Detect payload and compare with original
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(originalPayload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Introduce a corruption in one data cell
        int[][] dataCellCoordinates = {{8, 0}, {9, 0}, {10, 0}};
        matrix[dataCellCoordinates[0][0]][dataCellCoordinates[0][1]] = !matrix[dataCellCoordinates[0][0]][dataCellCoordinates[0][1]];

        // Validate the matrix, expecting it to fail
        assertFalse(Main.validate(matrix), "Matrix validation should fail due to corruption");

        // Attempting to detect payload should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Matrix validation failed", exception.getMessage(), "Correct exception message for corrupted matrix");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Introduce a corruption in one finder pattern cell
        int[][] finderCellCoordinates = {{2, 2}, {2, 4}, {4, 2}};
        matrix[finderCellCoordinates[0][0]][finderCellCoordinates[0][1]] = !matrix[finderCellCoordinates[0][0]][finderCellCoordinates[0][1]];

        // Validate the matrix, expecting it to fail
        assertFalse(Main.validate(matrix), "Matrix validation should fail due to finder corruption");

        // Attempting to detect payload should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Matrix validation failed", exception.getMessage(), "Correct exception message for corrupted finder");
    }
}