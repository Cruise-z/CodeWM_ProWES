import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test just ensures that Main.main() runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertTrue(isValid);
        assertEquals(payload, detectedPayload);
        assertTrue(asciiRender.matches("[.#\\n]{21}"));
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int dataSize = ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE).size();

        // Flip a data bit
        boolean[] bits = ModuleMatrix.readBits(matrix, dataSize);
        bits[0] = !bits[0];
        ModuleMatrix.writeBits(matrix, bits);

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}