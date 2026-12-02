import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Smoke test to ensure Main.main runs without exceptions
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should run without throwing exceptions", e);
        }
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Render and validate
        String asciiRender = Main.renderAscii(matrix);
        assertTrue(asciiRender.contains("#")); // Ensure some black cells are present
        assertTrue(asciiRender.contains(".")); // Ensure some white cells are present
        assertEquals(21 * 22, asciiRender.length()); // 21 rows * (21 cols + newline)

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Encoded matrix should be valid");

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Decoded payload should match the original");
    }

    @Test
    public void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (!ModuleMatrix.inReservedArea(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    break;
                }
            }
        }

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix should be invalid after flipping a data bit");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one cell in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix should be invalid after altering a finder cell");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }
}