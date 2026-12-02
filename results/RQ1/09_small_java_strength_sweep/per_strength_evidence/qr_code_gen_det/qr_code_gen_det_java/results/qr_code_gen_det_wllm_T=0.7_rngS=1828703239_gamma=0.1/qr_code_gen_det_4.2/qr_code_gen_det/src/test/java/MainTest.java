
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Verify that Main.main() runs without exceptions or side effects.
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayloadRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Original payload must match detected payload after encode and decode.");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII must not be null.");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII must have 21 lines for a 21x21 matrix.");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random data bit (excluding reserved cells)
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        int randomIndex = (int) (Math.random() * dataCells.size());
        int[] cellToFlip = dataCells.get(randomIndex);
        matrix[cellToFlip[0]][cellToFlip[1]] = !matrix[cellToFlip[0]][cellToFlip[1]];

        assertFalse(Main.validate(matrix), "Matrix with flipped data bit must be invalid.");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with flipped data bit must throw on detect.");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a random cell in a finder pattern (top-left)
        int randomRow = (int) (Math.random() * 7);
        int randomCol = (int) (Math.random() * 7);
        matrix[randomRow][randomCol] = !matrix[randomRow][randomCol];

        assertFalse(Main.validate(matrix), "Matrix with altered finder pattern must be invalid.");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with altered finder pattern must throw on detect.");
    }
}