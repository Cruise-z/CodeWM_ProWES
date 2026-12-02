import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain_smokeRun() {
        // This test ensures that Main.main() can run without throwing any exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip_encodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match original payload");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "ASCII rendering should not be null");
        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 lines");

        boolean valid = Main.validate(matrix);
        assertTrue(valid, "Matrix validation should pass");
    }

    @Test
    public void testCorruption_dataCellFlip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit to introduce corruption
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        List<int[]> cells = matrixGenerator.dataCellsOrder(Main.MATRIX_SIZE);
        int[] cellToCorrupt = cells.get(0); // Flip the first data cell
        matrix[cellToCorrupt[0]][cellToCorrupt[1]] = !matrix[cellToCorrupt[0]][cellToCorrupt[1]];

        boolean valid = Main.validate(matrix);
        assertFalse(valid, "Matrix validation should fail due to data corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "detectPayload should throw IllegalArgumentException due to data corruption");
    }

    @Test
    public void testCorruption_finderPatternAlter() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in a finder pattern to introduce corruption
        matrix[2][2] = !matrix[2][2]; // Flip a cell in the top-left finder pattern

        boolean valid = Main.validate(matrix);
        assertFalse(valid, "Matrix validation should fail due to finder pattern corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "detectPayload should throw IllegalArgumentException due to finder pattern corruption");
    }
}