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
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "TEST";
        
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length);
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "CORRUPT";
        
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int dataSize = Main.encodeToMatrix("A").length * Main.encodeToMatrix("A")[0].length - 9 * 8; // Assuming 9*8 bits are reserved
        
        for (int i = 0; i < dataSize; i++) {
            boolean[][] corruptMatrix = deepCopy(matrix);
            
            // Flip one bit in the matrix
            int bitIndex = 9 * 8 + i;  // Start after header and checksum
            int rowIndex = bitIndex / 21;
            int colIndex = bitIndex % 21;
            corruptMatrix[rowIndex][colIndex] = !corruptMatrix[rowIndex][colIndex];
            
            assertFalse(Main.validate(corruptMatrix));
            assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(corruptMatrix));
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER";
        
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int[] positions = { 0, 0, 0, 21 - 7, 21 - 7, 0 };

        for (int i = 0; i < positions.length; i += 2) {
            boolean[][] corruptMatrix = deepCopy(matrix);
            
            // Find the corner of the finder and alter it
            int rowIndex = positions[i];
            int colIndex = positions[i + 1];

            // Flip one bit outside the 7x7 area to corrupt the quiet zone
            int quietRowIndex = rowIndex + 7;
            int quietColIndex = colIndex + 7;

            if (quietRowIndex < 21 && quietColIndex < 21) {
                corruptMatrix[quietRowIndex][quietColIndex] = !corruptMatrix[quietRowIndex][quietColIndex];
            }

            assertFalse(Main.validate(corruptMatrix));
            assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(corruptMatrix));
        }
    }

    private boolean[][] deepCopy(boolean[][] matrix) {
        boolean[][] copy = new boolean[matrix.length][];
        for (int i = 0; i < matrix.length; i++) {
            copy[i] = matrix[i].clone();
        }
        return copy;
    }
}