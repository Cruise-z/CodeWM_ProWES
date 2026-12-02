import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMainSmokeRun() {
        // Run the main method to ensure it executes without exceptions
        Main.main(new String[]{});
    }

    @Test
    void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Render the matrix for stability and dimension check
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(21, asciiRendering.split("\n").length);
        
        // Validate the matrix
        assertTrue(Main.validate(matrix));
        
        // Detect the payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (ensure it's not a reserved cell)
        for (int row = 0; row < Main.MATRIX_SIZE; row++) {
            for (int col = 0; col < Main.MATRIX_SIZE; col++) {
                if (!isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    break;
                }
            }
        }
        
        // Validate the corrupted matrix should fail
        assertFalse(Main.validate(matrix));
        
        // Detecting payload from corrupted matrix should throw exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one cell of the top-left finder pattern
        matrix[1][1] = !matrix[1][1];
        
        // Validate the corrupted matrix should fail
        assertFalse(Main.validate(matrix));
        
        // Detecting payload from corrupted matrix should throw exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    private boolean isReserved(int row, int col) {
        // Check if the position is part of any finder pattern or quiet zone
        return (row < 7 && col < 7) ||
               (row < 7 && col > Main.MATRIX_SIZE - 8) ||
               (row > Main.MATRIX_SIZE - 8 && col < 7);
    }
}