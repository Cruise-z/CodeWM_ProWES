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
        
        // Render the matrix to ASCII
        String asciiRender = Main.renderAscii(matrix);
        assertNotNull(asciiRender);
        assertEquals(21, asciiRender.split("\n").length); // 21 lines for a 21x21 matrix
        
        // Detect the payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixture, detectedPayload);
    }

    @Test
    public void testDataCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip a non-reserved data bit to corrupt the matrix
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!ModuleMatrix.isReserved(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    break;
                }
            }
        }
        
        // Validate the corrupted matrix
        assertFalse(Main.validate(matrix));
        
        // Attempt to detect the payload
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Alter a finder pattern cell to corrupt the matrix
        matrix[0][0] = !matrix[0][0]; // Modify a part of the top-left finder pattern
        
        // Validate the corrupted matrix
        assertFalse(Main.validate(matrix));
        
        // Attempt to detect the payload
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
    
    // Helper class to access the package-private isReserved method
    private static class ModuleMatrix {
        static boolean isReserved(int row, int col) {
            // Check if the cell is within a finder pattern or its quiet zone
            return (row < 8 && col < 8) || (row < 8 && col >= 14) || (row >= 14 && col < 8);
        }
    }
}