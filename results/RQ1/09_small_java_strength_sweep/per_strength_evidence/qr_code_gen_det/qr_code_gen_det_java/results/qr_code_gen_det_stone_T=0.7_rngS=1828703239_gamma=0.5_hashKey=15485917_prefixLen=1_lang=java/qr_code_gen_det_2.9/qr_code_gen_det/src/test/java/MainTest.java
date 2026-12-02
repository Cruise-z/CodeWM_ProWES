import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main does not produce any side effects or output, we just check for normal exit
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String ascii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(ascii.length(), 421); // 21 lines of 21 characters each plus 20 newlines
        assertEquals(fixture, detectedPayload);
    }

    @Test
    public void testDataCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip a non-reserved data bit
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!ModuleMatrix.isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    return; // Exit after flipping one bit
                }
            }
        }
        fail("No non-reserved bits found to corrupt");
    }

    @Test
    public void testFinderCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Alter a finder pattern cell
        FinderPattern fp = new FinderPattern();
        for (int pos : ModuleMatrix.FINDER_POSITIONS) {
            for (int i = 0; i < FinderPattern.SIZE; i++) {
                for (int j = 0; j < FinderPattern.SIZE; j++) {
                    matrix[pos + i][pos + j] = !matrix[pos + i][pos + j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    return; // Exit after altering one finder cell
                }
            }
        }
        fail("No finder pattern cells found to corrupt");
    }
}