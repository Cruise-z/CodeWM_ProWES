import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Payload should match after encode and detect");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "ASCII rendering should not be null");
        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 lines");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix should be valid after encoding");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        List<int[]> dataCoordinates = new ModuleMatrix().dataCellsOrder(matrix.length);
        int[] coordinateToFlip = dataCoordinates.get(0); // Choose the first data cell
        matrix[coordinateToFlip[0]][coordinateToFlip[1]] = !matrix[coordinateToFlip[0]][coordinateToFlip[1]];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix should be invalid after data corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detect should throw exception on invalid matrix");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0]; // Alter the top-left finder pattern

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix should be invalid after finder corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detect should throw exception on invalid matrix");
    }

    // Helper class for ModuleMatrix to access its methods
    private static class ModuleMatrix extends Main.ModuleMatrix {}
}