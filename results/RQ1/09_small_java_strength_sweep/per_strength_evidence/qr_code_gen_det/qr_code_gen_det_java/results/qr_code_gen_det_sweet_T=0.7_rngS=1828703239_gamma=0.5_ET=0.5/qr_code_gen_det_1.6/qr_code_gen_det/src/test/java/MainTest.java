import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and verify it completes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Verify the ASCII rendering is correct
        assertEquals("...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................\n" +
                     "...............................", ascii);
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);

        // Verify the detected payload matches the original payload
        assertEquals(payload, detectedPayload);

        // Verify the matrix is valid
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        matrix[8][8] = !matrix[8][8];

        // Verify the matrix is no longer valid
        assertFalse(Main.validate(matrix));

        // Verify detecting the payload throws an exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[2][2] = !matrix[2][2];

        // Verify the matrix is no longer valid
        assertFalse(Main.validate(matrix));

        // Verify detecting the payload throws an exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }
}