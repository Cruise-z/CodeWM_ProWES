
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Ensures that the main method runs without exceptions or side effects.
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(qrMatrix);

        assertEquals(payload, detectedPayload, "Original payload must be equal to detected payload");
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(qrMatrix);

        assertNotNull(ascii, "ASCII rendering must not be null");
        assertEquals(21, ascii.split("\n").length, "ASCII rendering must have 21 lines for a 21x21 matrix");
        ascii.lines().forEach(line -> assertEquals(21, line.length(), "Each ASCII line must have 21 characters"));
    }

    @Test
    public void testDataCellFlipRejection() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);

        // Flip a random non-reserved data bit
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(21);
        int[] cellToFlip = dataCells.get(0); // Flipping the first data bit for simplicity
        qrMatrix[cellToFlip[0]][cellToFlip[1]] = !qrMatrix[cellToFlip[0]][cellToFlip[1]];

        assertFalse(Main.validate(qrMatrix), "Matrix with flipped data bit should not be valid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(qrMatrix);
        });
        assertNotNull(exception, "Attempt to decode should throw IllegalArgumentException for invalid matrix");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);

        // Corrupt one cell of the top-left finder pattern
        qrMatrix[0][0] = !qrMatrix[0][0];

        assertFalse(Main.validate(qrMatrix), "Matrix with corrupted finder pattern should not be valid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(qrMatrix);
        });
        assertNotNull(exception, "Attempt to decode should throw IllegalArgumentException for invalid matrix");
    }
}