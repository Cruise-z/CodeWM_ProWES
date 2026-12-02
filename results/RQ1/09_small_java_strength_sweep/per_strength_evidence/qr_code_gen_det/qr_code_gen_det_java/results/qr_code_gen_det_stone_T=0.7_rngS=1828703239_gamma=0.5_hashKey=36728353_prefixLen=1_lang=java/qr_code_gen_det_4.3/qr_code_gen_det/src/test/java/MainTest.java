import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testSmokeRun() {
        // Run main to ensure it does not throw any exceptions
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should run without exceptions", e);
        }
    }

    @Test
    void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Validate the generated matrix
        assertTrue(Main.validate(matrix));
        
        // Render the ASCII representation for stability check
        String asciiRendering = Main.renderAscii(matrix);
        assertTrue(asciiRendering.length() == 442); // 21 lines of 21 chars + 21 newlines
        
        // Detect the payload and compare with the original
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (ensure not reserved)
        for (int row = 0; row < 21; row++) {
            for (int col = 0; col < 21; col++) {
                if (!new ModuleMatrix().reserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    break;
                }
            }
            if (!Arrays.stream(matrix[row]).allMatch(b -> new ModuleMatrix().reserved(row, Arrays.asList(matrix[row]).indexOf(b)))) {
                break;
            }
        }
        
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
        
        // Modify one of the finder patterns
        new Main.FinderPattern().PATTERN[1][1] = !new Main.FinderPattern().PATTERN[1][1];
        new Main.FinderPattern().apply(matrix, 0, 0);
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }
}