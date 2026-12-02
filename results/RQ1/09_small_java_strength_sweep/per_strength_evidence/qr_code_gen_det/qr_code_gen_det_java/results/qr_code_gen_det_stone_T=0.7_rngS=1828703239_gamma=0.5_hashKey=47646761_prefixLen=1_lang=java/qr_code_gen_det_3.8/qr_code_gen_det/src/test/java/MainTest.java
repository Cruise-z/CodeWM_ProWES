import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Run the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
    }

    @Test
    public void testAsciiRendering() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, ascii.split("\n").length, "Matrix must be 21 lines tall.");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "CORRUPTED";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int dataSize = 21 * 21 - 57 * 2;  // Calculate number of data cells excluding finder patterns and quiet zones

        // Flip one bit in the data area
        for (int i = 0; i < dataSize; i++) {
            int bitIndex = 57 * 2 + i;  // Start after all finder patterns and quiet zone
            int rowIndex = bitIndex / 21;
            int colIndex = bitIndex % 21;
            if (!(ModuleMatrix.isInFinderZone(rowIndex, colIndex) || ModuleMatrix.isQuietZone(rowIndex, colIndex))) {
                matrix[rowIndex][colIndex] = !matrix[rowIndex][colIndex];
                break;
            }
        }

        assertFalse(Main.validate(matrix), "Matrix with flipped data bit should be invalid.");
        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.detectPayload(matrix),
            "Decoding invalid matrix should throw an exception"
        );
        assertNotNull(exception.getMessage(), "Exception message should be provided.");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the finder pattern at top-left (0, 0)
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j];
            }
        }

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid.");
        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.detectPayload(matrix),
            "Decoding invalid matrix should throw an exception"
        );
        assertNotNull(exception.getMessage(), "Exception message should be provided.");
    }
}