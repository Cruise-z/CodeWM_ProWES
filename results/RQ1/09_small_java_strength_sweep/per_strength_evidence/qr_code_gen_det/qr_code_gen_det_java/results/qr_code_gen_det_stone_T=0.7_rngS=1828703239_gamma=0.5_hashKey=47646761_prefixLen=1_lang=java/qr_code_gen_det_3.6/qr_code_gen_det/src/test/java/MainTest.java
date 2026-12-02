import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main completes without exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String decodedPayload = Main.detectPayload(matrix);

        assertEquals(420, ascii.length(), "ASCII rendering should have 21 lines, each line 20 chars long plus newline");
        assertTrue(isValid, "Encoded matrix should be valid");
        assertEquals(payload, decodedPayload, "Decoded payload should match the original");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        int dataSize = 21 * 21 - 57 * 2;  // 57 cells are reserved for finder patterns and quiet zones
        List<int[]> dataCells = new ModuleMatrix().dataCellsOrder(21);
        int bitIndex = 0;  // Index of the bit to corrupt

        int[] pos = dataCells.get(bitIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];  // Flip the bit

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        assertFalse(isValid, "Matrix with flipped data bit should be invalid");
        assertEquals("Invalid matrix", exception.getMessage(), "Detecting payload from an invalid matrix should throw an exception with the expected message");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a cell in one of the finder patterns
        int finderRow = 0;
        int finderCol = 0;
        int quietZoneSize = 1;

        List<int[]> quietZoneCells = new FinderPattern().quietZoneCells(finderRow, finderCol, quietZoneSize);
        int quietZoneIndex = 0;  // Index of the cell within the quiet zone to corrupt
        int[] pos = quietZoneCells.get(quietZoneIndex);

        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];  // Flip the cell

        boolean isValid = Main.validate(matrix);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        assertFalse(isValid, "Matrix with flipped finder quiet zone bit should be invalid");
        assertEquals("Invalid matrix", exception.getMessage(), "Detecting payload from an invalid matrix should throw an exception with the expected message");
    }
}