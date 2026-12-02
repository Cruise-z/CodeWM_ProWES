import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        String ascii = Main.renderAscii(matrix);
        assertEquals(21 * 22, ascii.length(), "ASCII representation should have 21 lines of 21 characters each plus 1 character for the newline.");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix should be valid after encoding.");

        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload, "Detected payload should match the original payload.");
    }

    @Test
    public void testDataCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!ModuleMatrix.isReserved(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    break;
                }
            }
        }

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix should not be valid after flipping a data bit.");

        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Detecting payload should throw an exception for invalid matrix.");
    }

    @Test
    public void testFinderCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a finder pattern cell
        matrix[2][2] = !matrix[2][2];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix should not be valid after corrupting a finder pattern cell.");

        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Detecting payload should throw an exception for invalid matrix.");
    }
}