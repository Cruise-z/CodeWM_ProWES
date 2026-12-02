import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Run the main method to ensure it executes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        
        assertNotNull(matrix);
        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        
        assertNotNull(asciiRender);
        assertEquals(21, asciiRender.split("\n").length);
    }

    @Test
    public void testValidateAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit (not in reserved cells)
        int flippedRow = 8;
        int flippedCol = 8;
        matrix[flippedRow][flippedCol] = !matrix[flippedRow][flippedCol];
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter a finder pattern cell
        int alteredRow = 3;
        int alteredCol = 3;
        matrix[alteredRow][alteredCol] = !matrix[alteredRow][alteredCol];
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}