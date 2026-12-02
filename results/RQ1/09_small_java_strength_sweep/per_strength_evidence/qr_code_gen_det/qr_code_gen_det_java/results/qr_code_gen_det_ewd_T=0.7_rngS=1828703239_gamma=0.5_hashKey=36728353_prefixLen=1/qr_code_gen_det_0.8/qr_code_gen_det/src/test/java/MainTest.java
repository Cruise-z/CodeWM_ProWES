import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Run the main method to ensure it executes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String rendered = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
        assertEquals(21, rendered.split("\n").length, "Rendered ASCII should have 21 lines");
        for (String line : rendered.split("\n")) {
            assertEquals(21, line.length(), "Each line should have 21 characters");
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip one data bit (ensure it's not a reserved cell)
        for (int i = 8; i < 14; i++) {  // Skip reserved finder pattern cells
            for (int j = 8; j < 14; j++) {
                if (!matrix[i][j]) {  // Ensure we're flipping a non-reserved cell
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Revert the change for the next iteration
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter one cell in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        // Reset the change
        matrix[1][1] = !matrix[1][1];

        // Alter one cell in the top-right finder pattern
        int size = matrix.length;
        matrix[1][size - 6] = !matrix[1][size - 6];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        // Reset the change
        matrix[1][size - 6] = !matrix[1][size - 6];

        // Alter one cell in the bottom-left finder pattern
        matrix[size - 6][1] = !matrix[size - 6][1];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}