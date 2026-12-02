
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

        assertNotNull(ascii, "Rendered ASCII must not be null");
        assertEquals(Main.ModuleMatrix.SIZE, ascii.split("\n").length, "Rendered ASCII must have 21 lines for a 21x21 matrix");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);

        // Flip a random data bit (excluding reserved cells)
        boolean flipped = false;
        for (int r = 0; r < Main.ModuleMatrix.SIZE && !flipped; r++) {
            for (int c = 0; c < Main.ModuleMatrix.SIZE && !flipped; c++) {
                if (!isReservedCell(r, c)) {
                    qrMatrix[r][c] = !qrMatrix[r][c];
                    flipped = true;
                }
            }
        }

        assertFalse(Main.validate(qrMatrix), "Matrix with flipped data bit must be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(qrMatrix);
        });
        assertNotNull(exception.getMessage(), "Exception message must not be null on invalid matrix");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        qrMatrix[0][0] = !qrMatrix[0][0];

        assertFalse(Main.validate(qrMatrix), "Matrix with altered finder pattern must be invalid");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(qrMatrix);
        });
        assertNotNull(exception.getMessage(), "Exception message must not be null on invalid matrix");
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 9 && col < 9) || (row < 9 && col >= (Main.ModuleMatrix.SIZE - 9)) || (row >= (Main.ModuleMatrix.SIZE - 9) && col < 9);
    }
}