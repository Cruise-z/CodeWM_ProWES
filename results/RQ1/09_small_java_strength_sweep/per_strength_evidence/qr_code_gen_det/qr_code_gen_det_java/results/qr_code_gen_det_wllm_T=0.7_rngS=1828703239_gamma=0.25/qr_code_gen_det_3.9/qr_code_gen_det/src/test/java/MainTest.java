
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod() {
        // Call the main method and ensure it returns without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertFalse(ascii.isEmpty());
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testDataOverflow() {
        // Generate a payload larger than allowed by the matrix
        String payload = "A".repeat(249);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.encodeToMatrix(payload);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testMatrixTamperingData() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Tamper with one data bit
        for (int y : new int[]{12, 15}) { // Choose a random cell not part of the finders
            for (int x : new int[]{12, 15}) {
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix));
                Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                    Main.detectPayload(matrix);
                });
                assertNotNull(exception.getMessage());

                // Restore to original for next iteration
                matrix[y][x] = !matrix[y][x];
            }
        }
    }

    @Test
    public void testMatrixTamperingFinder() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Tamper with one cell in a finder pattern
        for (int y : new int[]{1}) { // Choose a random cell within the top-left finder pattern
            for (int x : new int[]{1}) {
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix));
                Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                    Main.detectPayload(matrix);
                });
                assertNotNull(exception.getMessage());

                // Restore to original for next iteration
                matrix[y][x] = !matrix[y][x];
            }
        }
    }
}