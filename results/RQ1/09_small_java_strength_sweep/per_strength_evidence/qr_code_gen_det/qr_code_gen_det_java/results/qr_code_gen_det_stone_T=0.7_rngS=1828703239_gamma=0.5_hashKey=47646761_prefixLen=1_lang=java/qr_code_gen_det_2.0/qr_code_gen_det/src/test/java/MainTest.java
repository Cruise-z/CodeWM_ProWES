import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with empty arguments
        Main.main(new String[]{});
        // This test checks that Main.main completes without exceptions
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(fixture, decodedPayload, "Decoded payload should match the original");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "ASCII rendering should not be null");
        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 lines");
        assertEquals(21, ascii.split("\n")[0].length(), "Each line in ASCII rendering should have 21 characters");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix should be valid after encoding and decoding");
    }

    @Test
    public void testDataCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Flip one data bit (avoiding finder patterns and quiet zones)
        for (int i = 8; i < 12; i++) {
            for (int j = 8; j < 12; j++) {
                matrix[i][j] = !matrix[i][j];
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Corrupted matrix should throw on decode");
                assertFalse(Main.validate(matrix), "Corrupted matrix should fail validation");
                matrix[i][j] = !matrix[i][j]; // Flip back to original state
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Corrupt the top-left finder pattern
        matrix[0][0] = !matrix[0][0];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted finder should throw on decode");
        assertFalse(Main.validate(matrix), "Matrix with corrupted finder should fail validation");

        // Restore top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        // Corrupt the top-right finder pattern
        int size = ModuleMatrix.SIZE;
        int finderSize = FinderPattern.SIZE;
        matrix[0][size - finderSize] = !matrix[0][size - finderSize];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted finder should throw on decode");
        assertFalse(Main.validate(matrix), "Matrix with corrupted finder should fail validation");

        // Restore top-right finder pattern
        matrix[0][size - finderSize] = !matrix[0][size - finderSize];

        // Corrupt the bottom-left finder pattern
        matrix[size - finderSize][0] = !matrix[size - finderSize][0];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted finder should throw on decode");
        assertFalse(Main.validate(matrix), "Matrix with corrupted finder should fail validation");
    }
}