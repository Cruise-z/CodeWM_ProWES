import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMainSmoke() {
        // Run the main method to ensure it executes without errors
        Main.main(new String[]{});
    }

    @Test
    void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String rendered = Main.renderAscii(matrix);
        
        assertTrue(rendered.contains("HELLO"), "Rendered ASCII does not contain the original payload");
        assertEquals(21, Arrays.stream(rendered.split("\n")).count(), "Rendered ASCII does not have 21 lines");
        assertTrue(rendered.contains("#"), "Rendered ASCII does not contain black cells");
        assertTrue(rendered.contains("."), "Rendered ASCII does not contain white cells");
    }

    @Test
    void testValidateAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix), "Valid matrix failed validation");
        assertEquals(payload, Main.detectPayload(matrix), "Decoded payload does not match the original");
    }

    @Test
    void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (ensure not in reserved cells)
        int flippedRow = 4, flippedCol = 4;
        while (Main.FinderPattern.isReserved(flippedRow, flippedCol)) {
            flippedRow++;
            if (flippedRow >= 21) {
                flippedRow = 0;
                flippedCol++;
            }
        }
        matrix[flippedRow][flippedCol] = !matrix[flippedRow][flippedCol];
        
        assertFalse(Main.validate(matrix), "Corrupted matrix passed validation");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Decoding corrupted matrix did not throw IllegalArgumentException");
        assertTrue(exception.getMessage().contains("Matrix is invalid"));
    }

    @Test
    void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one finder pattern cell
        matrix[1][1] = !matrix[1][1];
        
        assertFalse(Main.validate(matrix), "Corrupted matrix passed validation");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Decoding corrupted matrix did not throw IllegalArgumentException");
        assertTrue(exception.getMessage().contains("Matrix is invalid"));
    }
}