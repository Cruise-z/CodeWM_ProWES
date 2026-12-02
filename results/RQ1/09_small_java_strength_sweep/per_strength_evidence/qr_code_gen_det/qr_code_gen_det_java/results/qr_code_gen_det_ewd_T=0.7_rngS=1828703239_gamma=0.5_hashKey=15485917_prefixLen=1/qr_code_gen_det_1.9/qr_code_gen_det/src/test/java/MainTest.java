import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String asciiRender = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length, "Matrix height must be 21");
        for (boolean[] row : matrix) {
            assertEquals(21, row.length, "Matrix width must be 21");
        }
        assertTrue(isValid, "Matrix must be valid after encoding");
        assertEquals(fixture, detectedPayload, "Detected payload must match the original payload");
    }

    @Test
    public void testDataCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        boolean[][] corruptedMatrix = matrix.clone();

        // Flip a data bit to corrupt the matrix
        for (int i = 0; i < corruptedMatrix.length; i++) {
            corruptedMatrix[i] = matrix[i].clone();
        }
        corruptedMatrix[8][8] = !corruptedMatrix[8][8]; // Flip a non-reserved bit

        boolean isValid = Main.validate(corruptedMatrix);
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        }, "Corrupted matrix must not be decodable");

        assertFalse(isValid, "Corrupted matrix must not be valid");
    }

    @Test
    public void testFinderCorruption() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        boolean[][] corruptedMatrix = matrix.clone();

        // Alter a finder pattern cell to corrupt the matrix
        for (int i = 0; i < corruptedMatrix.length; i++) {
            corruptedMatrix[i] = matrix[i].clone();
        }
        corruptedMatrix[0][0] = !corruptedMatrix[0][0]; // Alter a finder pattern bit

        boolean isValid = Main.validate(corruptedMatrix);
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(corruptedMatrix);
        }, "Corrupted matrix must not be decodable");

        assertFalse(isValid, "Corrupted matrix must not be valid");
    }
}