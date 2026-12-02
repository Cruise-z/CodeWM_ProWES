import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main() executes without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        // Assertions for roundtrip test
        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(isValid);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int bitCount = matrix.length * matrix[0].length;

        // Flip a non-reserved data bit to introduce corruption
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        List<int[]> dataCells = matrixGenerator.dataCellsOrder(matrix.length);
        if (dataCells.size() > 0) {
            int[] cellToCorrupt = dataCells.get(0);
            matrix[cellToCorrupt[0]][cellToCorrupt[1]] = !matrix[cellToCorrupt[0]][cellToCorrupt[1]];

            // Validate should fail
            assertFalse(Main.validate(matrix));

            // Detection should throw an exception
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Main.detectPayload(matrix);
            });
            assertNotNull(exception.getMessage());
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int bitCount = matrix.length * matrix[0].length;

        // Corrupt a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        // Validate should fail
        assertFalse(Main.validate(matrix));

        // Detection should throw an exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}