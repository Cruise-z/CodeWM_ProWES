import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

## src/test/java/MainTest.java
class MainTest {

    @Test
    void testMainSmokeRun() {
        // Run main to ensure it does not throw exceptions and returns without issues.
        Main.main(new String[]{});
    }

    @Test
    void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (ensure not a reserved or finder cell)
        int flippedRow = 8;
        int flippedCol = 8;
        while (Main.new ModuleMatrix().isReserved(flippedRow, flippedCol)) {
            flippedRow++;
            if (flippedRow >= 21) {
                flippedRow = 0;
                flippedCol++;
            }
            if (flippedCol >= 21) {
                throw new IllegalStateException("No non-reserved cell found to corrupt.");
            }
        }
        matrix[flippedRow][flippedCol] = !matrix[flippedRow][flippedCol];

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
        
        // Modify one pixel of the top-left finder pattern
        int finderPatternX = 3;
        int finderPatternY = 3;
        matrix[finderPatternX][finderPatternY] = !matrix[finderPatternX][finderPatternY];
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }
}