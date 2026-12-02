import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method to ensure it runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testValidateWithValidMatrix() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        boolean isValid = Main.validate(matrix);

        assertTrue(isValid, "Valid matrix should pass validation");
    }

    @Test
    public void testValidateWithCorruptedDataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data cell to corrupt the matrix
        matrix[1][1] = !matrix[1][1];

        boolean isValid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        assertFalse(isValid, "Corrupted matrix should fail validation");
        assertNotNull(exception, "Corrupted matrix should throw IllegalArgumentException on detection");
    }

    @Test
    public void testValidateWithCorruptedFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell to corrupt the matrix
        matrix[3][3] = !matrix[3][3];

        boolean isValid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        assertFalse(isValid, "Corrupted matrix should fail validation");
        assertNotNull(exception, "Corrupted matrix should throw IllegalArgumentException on detection");
    }

    @Test
    public void testRenderAsciiStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);

        // Expected ASCII rendering for a 21x21 matrix with the given payload
        String expectedAscii = 
            "###################............\n" +
            "#.....#.....#.....#............\n" +
            "#.....#.....#.....#............\n" +
            "#.....#.....#.....#............\n" +
            "###################............\n" +
            "#..............................\n" +
            "#..............................\n" +
            "#..............................\n" +
            "#..............................\n" +
            "#..............................\n" +
            "#..............................\n" +
            "#..............................\n" +
            "###################............\n" +
            "#.....#.....#.....#............\n" +
            "#.....#.....#.....#............\n" +
            "#.....#.....#.....#............\n" +
            "###################............\n" +
            "#..............................\n" +
            "#..............................\n" +
            "#..............................\n" +
            "#..............................\n" +
            "#..............................";

        assertEquals(expectedAscii, asciiRendering, "ASCII rendering should match the expected format");
    }
}