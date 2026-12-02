import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main completes without throwing exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Check dimensions
        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);

        // Check ASCII rendering
        String expectedAscii = "..######...............\n" +
                               "..#....#...............\n" +
                               "..#....#...............\n" +
                               "..######...............\n" +
                               ".......................\n" +
                               ".......................\n" +
                               ".......................\n" +
                               ".....#..................\n" +
                               "....###..................\n" +
                               ".....#..................\n" +
                               ".......................\n" +
                               ".......................\n" +
                               ".......................\n" +
                               "........######.........\n" +
                               "........#....#.........\n" +
                               "........#....#.........\n" +
                               "........######.........\n" +
                               ".......................\n" +
                               ".......................\n" +
                               ".......................\n" +
                               ".......................\n" +
                               ".......................";

        assertEquals(expectedAscii, ascii);
    }

    @Test
    public void testValidateAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Validate the matrix
        assertTrue(Main.validate(matrix));

        // Detect the payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit (e.g., the first data bit)
        matrix[0][8] = !matrix[0][8];

        // Validate the matrix (should fail)
        assertFalse(Main.validate(matrix));

        // Attempt to detect the payload (should throw exception)
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell (e.g., top-left corner's center cell)
        matrix[3][3] = !matrix[3][3];

        // Validate the matrix (should fail)
        assertFalse(Main.validate(matrix));

        // Attempt to detect the payload (should throw exception)
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }
}