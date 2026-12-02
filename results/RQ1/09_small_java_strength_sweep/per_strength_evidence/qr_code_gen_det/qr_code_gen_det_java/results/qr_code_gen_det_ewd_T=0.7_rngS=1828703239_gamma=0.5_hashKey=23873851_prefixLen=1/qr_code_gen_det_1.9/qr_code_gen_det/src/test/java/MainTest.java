import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main() executes without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertNotNull(ascii, "ASCII rendering should not be null");
        assertTrue(isValid, "Matrix should be valid");
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit to corrupt the matrix
        int bitIndex = 0;
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        List<int[]> order = matrixGenerator.dataCellsOrder(Main.MATRIX_SIZE);
        int[] coord = order.get(bitIndex);
        matrix[coord[0]][coord[1]] = !matrix[coord[0]][coord[1]];

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        assertFalse(isValid, "Matrix should be invalid after corruption");
        assertEquals("Checksum mismatch", exception.getMessage(), "Exception message should indicate checksum mismatch");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in a finder pattern to corrupt it
        matrix[1][1] = !matrix[1][1];

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });

        assertFalse(isValid, "Matrix should be invalid after finder pattern corruption");
        assertEquals("Invalid matrix", exception.getMessage(), "Exception message should indicate invalid matrix");
    }
}