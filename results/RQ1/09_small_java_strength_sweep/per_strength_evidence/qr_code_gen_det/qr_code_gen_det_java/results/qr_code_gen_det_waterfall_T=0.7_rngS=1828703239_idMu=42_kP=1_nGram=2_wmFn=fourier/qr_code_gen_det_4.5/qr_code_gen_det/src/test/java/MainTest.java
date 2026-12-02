import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Smoke test to ensure Main.main runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        // Test encoding and decoding a short payload
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(originalPayload, decodedPayload);
    }

    @Test
    public void testRenderAsciiStability() {
        // Test ASCII rendering stability
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length);
    }

    @Test
    public void testCorruptionRejectionDataCell() {
        // Test rejection of corrupted matrix by flipping a data cell
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        
        // Flip a data cell that is not in a reserved area
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!(i < 7 && j < 7) && !(i < 7 && j >= 14) && !(i >= 14 && j < 7)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    return; // Only need to flip one data cell to test
                }
            }
        }
        fail("Failed to find a data cell to corrupt");
    }

    @Test
    public void testCorruptionRejectionFinderPattern() {
        // Test rejection of corrupted matrix by altering a finder pattern
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        
        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}