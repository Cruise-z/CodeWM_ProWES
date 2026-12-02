import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main completes without exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecode() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String decoded = Main.detectPayload(matrix);
        assertEquals(payload, decoded);
    }

    @Test
    public void testAsciiRendering() {
        String payload = "ASCII_RENDER_TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 lines");
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length(), "Each ASCII line should have 21 characters");
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "CORRUPTED";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int bitIndex = 50;  // Arbitrarily select bit index to corrupt
        matrix[bitIndex / 21][bitIndex % 21] = !matrix[bitIndex / 21][bitIndex % 21];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER_CORRUPTED";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int finderPatternX = 5;  // Arbitrarily select cell within finder pattern at (0, 0) to corrupt
        int finderPatternY = 5;
        matrix[finderPatternX][finderPatternY] = !matrix[finderPatternX][finderPatternY];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}