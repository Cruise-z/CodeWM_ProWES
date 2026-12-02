import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        Main.main(new String[]{});
        // Main.main should run without exceptions or IO side effects
    }

    @Test
    public void testRoundTripEncodingDetection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        String asciiRendering = Main.renderAscii(matrix);
        assertTrue(asciiRendering.matches("[.#\\n]{441}"));
        assertEquals(21, asciiRendering.split("\n").length);

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid);

        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt one non-reserved data bit
        List<int[]> order = ModuleMatrix.dataCellsOrder(21);
        int[] coordinate = order.get(19); // Example coordinate for data bit
        matrix[coordinate[0]][coordinate[1]] = !matrix[coordinate[0]][coordinate[1]];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid or corrupted matrix", exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt one cell in the top-left finder pattern
        matrix[2][2] = !matrix[2][2];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid or corrupted matrix", exception.getMessage());
    }
}