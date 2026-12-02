import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test just ensures that Main.main() runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundTripEncodingDecoding() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(originalPayload, detectedPayload);

        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(21, asciiRendering.split("\n").length);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Flip a non-reserved data bit
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(21);
        int[] firstDataCell = dataOrder.get(0);
        matrix[firstDataCell[0]][firstDataCell[1]] = !matrix[firstDataCell[0]][firstDataCell[1]];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Alter a finder pattern cell
        matrix[3][3] = !matrix[3][3];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}