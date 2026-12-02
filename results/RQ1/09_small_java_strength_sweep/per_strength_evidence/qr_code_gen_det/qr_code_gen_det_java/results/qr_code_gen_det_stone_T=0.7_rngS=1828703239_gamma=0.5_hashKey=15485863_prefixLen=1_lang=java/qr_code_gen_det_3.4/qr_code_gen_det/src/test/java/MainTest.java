import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test simply calls Main.main to ensure it runs without exceptions.
        Main.main(new String[0]);
        assertTrue(true, "Main.main() should return without exceptions.");
    }

    @Test
    public void testRoundtripEncodingDecoding() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Render matrix for visual inspection (not critical for test, but useful)
        String ascii = Main.renderAscii(matrix);
        assertFalse(ascii.isEmpty(), "Rendered ASCII string should not be empty.");

        // Validate the matrix
        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix validation should succeed.");

        // Detect payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(originalPayload, detectedPayload, "Detected payload should match the original.");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupt one data cell
        int dataCellIndex = 0;
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        int[] dataCellPosition = dataOrder.get(dataCellIndex);
        matrix[dataCellPosition[0]][dataCellPosition[1]] = !matrix[dataCellPosition[0]][dataCellPosition[1]];

        // Validate the matrix, expect failure
        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix validation should fail with corrupted data cell.");

        // Attempt to detect payload, expect exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Matrix validation failed", exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupt one cell in the top-left finder pattern
        int topLeftFinderX = 0;
        int topLeftFinderY = 0;
        int corruptionX = topLeftFinderX + 3;
        int corruptionY = topLeftFinderY + 3;
        matrix[corruptionX][corruptionY] = !matrix[corruptionX][corruptionY];

        // Validate the matrix, expect failure
        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix validation should fail with corrupted top-left finder.");

        // Attempt to detect payload, expect exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Matrix validation failed", exception.getMessage());
    }
}