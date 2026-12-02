import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main() runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundtripEncodingDecoding() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(isValid);
        assertEquals(payload, detectedPayload);
        assertFalse(asciiRender.isEmpty()); // Ensure ASCII rendering is not empty
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int dataCellIndex = 0; // Choose an arbitrary data cell index to corrupt

        List<int[]> order = ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        int[] dataCellCoord = order.get(dataCellIndex);
        matrix[dataCellCoord[0]][dataCellCoord[1]] = !matrix[dataCellCoord[0]][dataCellCoord[1]]; // Flip the bit

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the top-left finder pattern
        matrix[3][3] = !matrix[3][3];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}