import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main completes without throwing any exceptions.
        Main.main(new String[]{});
        // Since Main.main is deterministic and does not perform any I/O, we only need to verify it runs without errors.
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Matrix validation failed");
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload does not match original payload");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip one data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(matrix.length);
        int bitToFlipIndex = dataCells.get(0)[0] * matrix.length + dataCells.get(0)[1];
        moduleMatrix.readBits(matrix, dataCells.size())[bitToFlipIndex] = !matrix[dataCells.get(0)[0]][dataCells.get(0)[1]];

        assertFalse(Main.validate(matrix), "Matrix validation should fail after bit flip");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detecting payload should throw exception after bit flip");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix validation should fail after altering a finder pattern cell");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detecting payload should throw exception after altering a finder pattern cell");
    }
}