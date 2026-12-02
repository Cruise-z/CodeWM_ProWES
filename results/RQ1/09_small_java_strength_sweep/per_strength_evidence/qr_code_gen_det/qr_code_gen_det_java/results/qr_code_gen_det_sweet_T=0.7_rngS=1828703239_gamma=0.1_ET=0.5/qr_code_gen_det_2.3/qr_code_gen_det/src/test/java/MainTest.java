
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with empty arguments
        Main.main(new String[]{});
        // This test ensures that Main.main runs without exceptions
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertNotNull(matrix);
        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testValidateMatrix() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Corrupt the matrix by flipping a data bit
        matrix[5][5] = !matrix[5][5];
        assertFalse(Main.validate(matrix));
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length);
        assertEquals(21, ascii.split("\n")[0].length());
    }

    @Test
    public void testCorruptionRejectionDataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit to corrupt the matrix
        matrix[10][10] = !matrix[10][10];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell to corrupt the matrix
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}