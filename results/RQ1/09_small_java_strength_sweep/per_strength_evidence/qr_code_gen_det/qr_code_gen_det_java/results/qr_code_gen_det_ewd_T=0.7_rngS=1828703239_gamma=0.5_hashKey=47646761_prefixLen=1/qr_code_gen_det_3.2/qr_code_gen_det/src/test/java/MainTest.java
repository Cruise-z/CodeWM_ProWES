
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main does not throw any exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRendering() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, ascii.split("\n").length, "Matrix must be 21 lines tall.");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "CORRUPTED";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix), "Matrix with flipped data bit should be invalid.");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding invalid matrix should throw an exception.");
                matrix[i][j] = !matrix[i][j]; // Flip back to original state
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("FINDER");

        // Alter a cell in the top-left finder pattern
        int finderPatternSize = Main.FinderPattern.TEMPLATE.length;
        int quietZoneSize = Main.ModuleMatrix.QUIET_ZONE_SIZE;
        int x = quietZoneSize;
        int y = quietZoneSize;
        for (int i = 0; i < finderPatternSize; i++) {
            for (int j = 0; j < finderPatternSize; j++) {
                matrix[x + i][y + j] = !matrix[x + i][y + j];
                assertFalse(Main.validate(matrix), "Matrix with altered finder pattern should be invalid.");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding invalid matrix should throw an exception.");
                matrix[x + i][y + j] = !matrix[x + i][y + j]; // Flip back to original state
            }
        }
    }
}