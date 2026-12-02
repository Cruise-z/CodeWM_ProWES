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
        String ascii = Main.renderAscii(matrix);
        boolean valid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(ascii.lines().count(), 21L, "ASCII rendering must have 21 lines for a 21x21 matrix");
        assertTrue(valid, "Encoded matrix must be valid");
        assertEquals(fixture, detectedPayload, "Decoded payload must match original");
    }

    @Test
    public void testCorruptionRejectionDataBitFlip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Flip a non-reserved data bit
        ModuleMatrix mm = new ModuleMatrix();
        List<int[]> coordinates = mm.dataCellsOrder(21);
        int[] coord = coordinates.get(0); // Flip the first data bit
        matrix[coord[0]][coord[1]] = !matrix[coord[0]][coord[1]];

        assertFalse(Main.validate(matrix), "Matrix with flipped data bit should be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Decoding invalid matrix should throw with message");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        
        // Alter a finder pattern cell
        FinderPattern fp = new FinderPattern();
        fp.apply(matrix, 0, 0); // Reapply the top-left finder pattern to corrupt it slightly

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Decoding invalid matrix should throw with message");
    }
}