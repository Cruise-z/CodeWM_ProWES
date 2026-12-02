
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and verify it completes successfully without exceptions
        Main.main(new String[]{}); // No assertions needed as the method should return normally without side effects
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertNotNull(matrix, "Matrix should not be null");
        assertEquals(21, matrix.length, "Matrix should be 21x21");
        for (boolean[] row : matrix) {
            assertEquals(21, row.length, "Each row should have 21 cells");
        }
        String renderedMatrix = Main.renderAscii(matrix);
        assertNotNull(renderedMatrix, "Rendered matrix should not be null");
        assertEquals(21, renderedMatrix.split("\n").length, "Rendered matrix should have 21 lines");
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix), "Matrix validation should pass for a correctly encoded matrix");

        // Corrupt the matrix to ensure invalidation
        matrix[0][0] = !matrix[0][0];
        assertFalse(Main.validate(matrix), "Matrix validation should fail for a corrupted matrix");
    }

    @Test
    public void testDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");

        // Corrupt the matrix to ensure payload decoding fails
        matrix[0][0] = !matrix[0][0];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                     "Detect payload should throw IllegalArgumentException for a corrupted matrix");
    }
}