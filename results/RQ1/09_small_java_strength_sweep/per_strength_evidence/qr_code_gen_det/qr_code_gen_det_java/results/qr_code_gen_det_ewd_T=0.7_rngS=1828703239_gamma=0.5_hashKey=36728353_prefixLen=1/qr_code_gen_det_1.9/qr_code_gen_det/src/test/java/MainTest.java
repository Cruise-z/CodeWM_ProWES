import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Run the main method to ensure it executes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        String asciiRender = Main.renderAscii(matrix);
        assertTrue(asciiRender.contains("#")); // Ensure some black cells are present
        assertTrue(asciiRender.contains(".")); // Ensure some white cells are present
        assertEquals(21, asciiRender.split("\n").length); // Ensure 21 lines for 21x21 matrix

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid);
    }

    @Test
    public void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (ensure it's not a reserved cell)
        for (int row = 8; row < Main.MATRIX_SIZE; row++) {
            for (int col = 8; col < Main.MATRIX_SIZE; col++) {
                if (!ModuleMatrix.isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    break;
                }
            }
        }

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one cell in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    private static class ModuleMatrix {
        private static boolean isReserved(int row, int col) {
            // Top-left
            if ((row >= 0 && row <= 7) && (col >= 0 && col <= 7)) return true;
            // Top-right
            if ((row >= 0 && row <= 7) && (col >= 14 && col <= 21)) return true;
            // Bottom-left
            if ((row >= 14 && row <= 21) && (col >= 0 && col <= 7)) return true;
            // Quiet zones
            if ((row >= 0 && row <= 8) && (col == 8)) return true;
            if ((row == 7) && (col >= 0 && col <= 8)) return true;
            if ((row == 8) && (col >= 0 && col <= 8)) return true;
            if ((row >= 0 && row <= 8) && (col == 7)) return true;
            if ((row == 14) && (col >= 0 && col <= 7)) return true;
            if ((col == 14) && (row >= 0 && col <= 7)) return true;
            return false;
        }
    }
}