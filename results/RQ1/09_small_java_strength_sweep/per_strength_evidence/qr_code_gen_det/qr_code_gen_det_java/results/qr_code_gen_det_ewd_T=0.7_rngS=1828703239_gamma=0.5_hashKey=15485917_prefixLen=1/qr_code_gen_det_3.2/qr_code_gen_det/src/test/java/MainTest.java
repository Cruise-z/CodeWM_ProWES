import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main.main has assertions inside, any failure will be caught here
    }

    @Test
    public void testRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String asciiRender = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertNotNull(asciiRender);
        assertTrue(valid, "Matrix should be valid after encoding");
        assertEquals(fixture.length(), asciiRender.chars().filter(ch -> ch == '#').count() / 8 + 3, 
                     "Expected number of bits does not match actual bits set in the matrix");
        assertEquals(fixture, detectedPayload, "Decoded payload does not match original");
    }

    @Test
    public void testCorruptionRejection_dataCell() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip one bit that is not in a reserved area
        for (int row = 0; row < Main.ModuleMatrix.SIZE; row++) {
            for (int col = 0; col < Main.ModuleMatrix.SIZE; col++) {
                boolean[][] copy = copyMatrix(matrix);
                copy[row][col] = !copy[row][col];
                assertFalse(Main.validate(copy), "Matrix should be invalid after corrupting a data bit");
                
                try {
                    Main.detectPayload(copy);
                    fail("Expected IllegalArgumentException after corrupting a data bit");
                } catch (IllegalArgumentException e) {
                    // Expected
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Alter a single cell in the top-left finder pattern
        for (int i = 0; i < Main.FinderPattern.SIZE; i++) {
            for (int j = 0; j < Main.FinderPattern.SIZE; j++) {
                boolean[][] copy = copyMatrix(matrix);
                copy[i][j] = !copy[i][j];
                assertFalse(Main.validate(copy), "Matrix should be invalid after altering a finder pattern");
                
                try {
                    Main.detectPayload(copy);
                    fail("Expected IllegalArgumentException after altering a finder pattern");
                } catch (IllegalArgumentException e) {
                    // Expected
                }
            }
        }
    }

    private boolean[][] copyMatrix(boolean[][] original) {
        boolean[][] copy = new boolean[original.length][];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i].clone();
        }
        return copy;
    }
}