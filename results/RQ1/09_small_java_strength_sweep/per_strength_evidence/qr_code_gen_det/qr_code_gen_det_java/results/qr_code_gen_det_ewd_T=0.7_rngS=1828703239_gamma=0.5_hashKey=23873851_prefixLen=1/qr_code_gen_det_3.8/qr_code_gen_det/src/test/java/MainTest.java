import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain_smokeRun() {
        // This tests that Main.main() can run end-to-end without throwing exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundTrip_encodeDecodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertNotNull(ascii, "Rendered ASCII must not be null");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII must have 21 lines");
        assertTrue(valid, "Matrix must be valid");
        assertEquals(payload, detectedPayload, "Detected payload must match original payload");
    }

    @Test
    public void testCorruption_dataCellFlip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a non-reserved data bit to corrupt the matrix
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(Main.MATRIX_SIZE);
        int[] cellToCorrupt = dataCells.get(0);
        matrix[cellToCorrupt[0]][cellToCorrupt[1]] = !matrix[cellToCorrupt[0]][cellToCorrupt[1]];

        boolean valid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        
        assertFalse(valid, "Matrix must not be valid after corruption");
        assertNotNull(exception, "detectPayload must throw IllegalArgumentException on invalid matrix");
    }

    @Test
    public void testCorruption_finderPatternAlter() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter a cell in a finder pattern to corrupt the matrix
        matrix[1][1] = !matrix[1][1];

        boolean valid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        
        assertFalse(valid, "Matrix must not be valid after finder pattern corruption");
        assertNotNull(exception, "detectPayload must throw IllegalArgumentException on invalid matrix");
    }
}