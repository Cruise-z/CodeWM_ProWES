import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Validate the matrix
        assertTrue(Main.validate(matrix));
        
        // Render ASCII and check dimensions
        String asciiRender = Main.renderAscii(matrix);
        assertEquals(21, asciiRender.split("\n").length);
        
        // Detect payload and compare with original
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixture, detectedPayload);
    }

    @Test
    public void testCorruptionRejectionDataBit() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip one non-reserved data bit
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    
                    // Validate should now fail
                    assertFalse(Main.validate(matrix));
                    
                    // Detect should throw IllegalArgumentException
                    assertThrows(IllegalArgumentException.class, () -> {
                        Main.detectPayload(matrix);
                    });
                    
                    // Flip it back for next iteration
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];
        
        // Validate should now fail
        assertFalse(Main.validate(matrix));
        
        // Detect should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    private boolean isReservedCell(int row, int col) {
        // Check for finder patterns and quiet zones
        return isQuietZone(row, col) || isFinderPatternCell(row, col);
    }

    private boolean isQuietZone(int row, int col) {
        // 1-cell quiet zone around each finder pattern
        return (row >= 0 && row <= 8 && col >= 0 && col <= 8) || // Top-left
               (row >= 0 && row <= 8 && col >= 13 && col <= 20) || // Top-right
               (row >= 13 && row <= 20 && col >= 0 && col <= 8); // Bottom-left
    }

    private boolean isFinderPatternCell(int row, int col) {
        // 7x7 finder pattern cells
        return (row >= 0 && row <= 6 && col >= 0 && col <= 6) || // Top-left
               (row >= 0 && row <= 6 && col >= 14 && col <= 20) || // Top-right
               (row >= 14 && row <= 20 && col >= 0 && col <= 6); // Bottom-left
    }
}