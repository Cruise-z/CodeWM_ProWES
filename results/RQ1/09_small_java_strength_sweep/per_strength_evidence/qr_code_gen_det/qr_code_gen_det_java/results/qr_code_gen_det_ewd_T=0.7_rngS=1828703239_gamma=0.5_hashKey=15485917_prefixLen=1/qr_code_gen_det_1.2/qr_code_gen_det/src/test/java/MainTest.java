import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length, "Matrix height must be 21");
        for (boolean[] row : matrix) {
            assertEquals(21, row.length, "Matrix width must be 21");
        }
        assertTrue(isValid, "Matrix must be valid after encoding");
        assertEquals(payload, detectedPayload, "Detected payload must match original payload");
        assertFalse(asciiRender.isEmpty(), "ASCII rendering must not be empty");
    }

    @Test
    public void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one non-reserved data bit
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(matrix.length);
        int[] cellToFlip = dataOrder.get(0); // First data cell
        matrix[cellToFlip[0]][cellToFlip[1]] = !matrix[cellToFlip[0]][cellToFlip[1]];

        assertFalse(Main.validate(matrix), "Matrix must be invalid after data cell corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding invalid matrix must throw exception");
    }

    @Test
    public void testFinderCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0]; // Alter the top-left finder pattern

        assertFalse(Main.validate(matrix), "Matrix must be invalid after finder pattern corruption");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding invalid matrix must throw exception");
    }
}