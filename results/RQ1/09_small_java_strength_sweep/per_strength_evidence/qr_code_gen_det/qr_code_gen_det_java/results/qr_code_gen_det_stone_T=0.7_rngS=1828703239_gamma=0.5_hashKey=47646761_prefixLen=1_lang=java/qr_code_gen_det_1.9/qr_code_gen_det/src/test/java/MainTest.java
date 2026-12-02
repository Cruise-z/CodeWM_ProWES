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
        assertTrue(!ascii.isEmpty(), "ASCII rendering should not be empty");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix should be valid");
    }

    @Test
    public void testDataCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Flip a non-reserved bit
        int flippedIndex = 21; // Example index, ensure it's not a reserved cell
        matrix[flippedIndex / 21][flippedIndex % 21] = !matrix[flippedIndex / 21][flippedIndex % 21];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix with flipped bit should be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Decoding invalid matrix should throw an exception");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Alter a cell in the top-left finder pattern
        matrix[3][3] = !matrix[3][3];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix with altered finder pattern should be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Decoding invalid matrix should throw an exception");
    }
}