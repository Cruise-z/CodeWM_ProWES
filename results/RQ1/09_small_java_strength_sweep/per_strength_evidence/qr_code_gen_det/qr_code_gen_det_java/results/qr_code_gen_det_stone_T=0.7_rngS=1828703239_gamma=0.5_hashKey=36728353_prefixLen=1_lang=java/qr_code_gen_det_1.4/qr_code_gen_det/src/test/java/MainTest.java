import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Test to ensure main() runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        String asciiRender = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));

        // Ensure ASCII rendering is correct
        assertEquals(21, asciiRender.split("\n").length);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (!ModuleMatrix.isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    return; // We only need to test one flipped bit
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        FinderPattern finderPattern = new FinderPattern();
        for (int row = 0; row < FinderPattern.SIZE; row++) {
            for (int col = 0; col < FinderPattern.SIZE; col++) {
                if ((row == 0 || row == FinderPattern.SIZE - 1 || col == 0 || col == FinderPattern.SIZE - 1) ||
                    (row == 1 || row == FinderPattern.SIZE - 2 || col == 1 || col == FinderPattern.SIZE - 2) ||
                    (row == 3 && col == 3)) {
                    matrix[row][col] = !matrix[row][col];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    return; // We only need to test one altered finder cell
                }
            }
        }
    }
}