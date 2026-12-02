import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMainSmokeRun() {
        // Ensure Main.main runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        
        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        assertEquals(441, asciiRender.chars().count()); // 21*21 characters plus 20 newlines
        assertTrue(asciiRender.contains("#")); // Ensure matrix contains black cells
        assertTrue(asciiRender.contains(".")); // Ensure matrix contains white cells
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a single data bit
        matrix[1][1] = !matrix[1][1];
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }

    @Test
    void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter a single cell in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }
}