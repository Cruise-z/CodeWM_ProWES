import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        Main.main(new String[]{});
        // Main.main should run without exceptions or IO side effects
    }

    @Test
    public void testRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix), "Matrix should be valid");
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload, "Decoded payload should match original");

        // Additional checks for ASCII rendering
        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 lines");
        assertEquals(21, ascii.split("\n")[0].length(), "Each line in ASCII rendering should have 21 characters");
    }

    @Test
    public void testDataBitFlipCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit in the matrix
        matrix[2][2] = !matrix[2][2];
        assertFalse(Main.validate(matrix), "Matrix should not be valid after flipping a data bit");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detecting payload should fail on invalid matrix");
    }

    @Test
    public void testFinderCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a cell in the top-left finder pattern
        matrix[FinderPattern.QUIET_ZONE_SIZE + 1][FinderPattern.QUIET_ZONE_SIZE + 1] = 
            !matrix[FinderPattern.QUIET_ZONE_SIZE + 1][FinderPattern.QUIET_ZONE_SIZE + 1];
        assertFalse(Main.validate(matrix), "Matrix should not be valid after corrupting the finder pattern");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detecting payload should fail on invalid matrix");
    }
}