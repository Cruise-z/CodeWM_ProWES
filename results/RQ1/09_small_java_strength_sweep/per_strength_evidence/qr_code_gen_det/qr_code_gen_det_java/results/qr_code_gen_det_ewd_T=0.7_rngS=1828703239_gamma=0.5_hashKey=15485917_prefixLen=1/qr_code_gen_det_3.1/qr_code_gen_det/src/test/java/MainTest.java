import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        Main.main(new String[]{});
        // This is a smoke test to ensure main runs without throwing exceptions
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String asciiRender = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertNotNull(asciiRender);
        assertEquals(21, asciiRender.split("\n").length);
        assertTrue(valid);
        assertEquals(fixture, detectedPayload);
    }

    @Test
    public void testCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip one bit that is not in a reserved area
        for (int row = 0; row < 21; row++) {
            for (int col = 0; col < 21; col++) {
                boolean[][] corruptedMatrix = copyMatrix(matrix);
                if (!isReserved(row, col)) {
                    corruptedMatrix[row][col] = !corruptedMatrix[row][col];
                    
                    assertFalse(Main.validate(corruptedMatrix));
                    assertThrows(IllegalArgumentException.class, () -> {
                        Main.detectPayload(corruptedMatrix);
                    });
                }
            }
        }
    }

    @Test
    public void testFinderCorruption() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");

        // Alter a single cell of the top-left finder pattern
        boolean[][] corruptedMatrix = copyMatrix(matrix);
        corruptedMatrix[0][0] = !corruptedMatrix[0][0];

        assertFalse(Main.validate(corruptedMatrix));
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        });
    }

    private boolean[][] copyMatrix(boolean[][] original) {
        boolean[][] copy = new boolean[original.length][];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i].clone();
        }
        return copy;
    }

    private boolean isReserved(int row, int col) {
        for (int pos : Main.ModuleMatrix.FINDER_POSITIONS) {
            if ((row >= pos && row <= pos + 6 && col >= 0 && col <= 6) || 
                (row >= 0 && row <= 6 && col >= pos && col <= pos + 6)) {
                return true;
            }
        }
        return false;
    }
}