import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without throwing exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
        assertTrue(Main.validate(matrix));

        String asciiRendering = Main.renderAscii(matrix);
        assertNotNull(asciiRendering);
        assertEquals(21, asciiRendering.split("\n").length); // 21 lines for 21x21 matrix
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        for (int row = 7; row < 21; row++) { // Skip reserved areas
            for (int col = 0; col < 21; col++) {
                if (!ModuleMatrix.isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertFalse(Main.validate(matrix));
                    // Restore the bit for next iteration
                    matrix[row][col] = !matrix[row][col];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        matrix[3][3] = !matrix[3][3];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertFalse(Main.validate(matrix));

        // Restore the bit
        matrix[3][3] = !matrix[3][3];

        // Alter a cell in the top-right finder pattern
        matrix[3][18] = !matrix[3][18];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertFalse(Main.validate(matrix));

        // Restore the bit
        matrix[3][18] = !matrix[3][18];

        // Alter a cell in the bottom-left finder pattern
        matrix[18][3] = !matrix[18][3];
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertFalse(Main.validate(matrix));

        // Restore the bit
        matrix[18][3] = !matrix[18][3];
    }
}