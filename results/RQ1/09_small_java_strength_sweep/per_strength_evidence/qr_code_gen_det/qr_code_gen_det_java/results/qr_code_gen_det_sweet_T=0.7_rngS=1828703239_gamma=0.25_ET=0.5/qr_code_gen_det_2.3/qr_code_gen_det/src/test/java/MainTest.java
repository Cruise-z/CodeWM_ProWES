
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
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "WORLD";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String expectedAscii = 
            "...######.#............." + "\n" +
            "...#....#.#............." + "\n" +
            "...######.#............." + "\n" +
            "...#.....#.............." + "\n" +
            "...#.....#.............." + "\n" +
            "...######..............." + "\n" +
            "........................" + "\n" +
            "........................" + "\n" +
            "........................" + "\n" +
            "........................" + "\n" +
            "........................" + "\n" +
            "........................" + "\n" +
            "........................" + "\n" +
            "........................" + "\n" +
            "........................" + "\n" +
            "........................" + "\n" +
            "........................" + "\n" +
            "........................" + "\n" +
            "........................" + "\n" +
            "........................" + "\n" +
            "........................" + "\n";
        assertEquals(expectedAscii, ascii, "ASCII rendering should match expected output");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a data bit
        matrix[10][10] = !matrix[10][10];
        assertFalse(Main.validate(matrix), "Matrix should be invalid after data corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message should not be null");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "QR";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder pattern corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message should not be null");
    }
}