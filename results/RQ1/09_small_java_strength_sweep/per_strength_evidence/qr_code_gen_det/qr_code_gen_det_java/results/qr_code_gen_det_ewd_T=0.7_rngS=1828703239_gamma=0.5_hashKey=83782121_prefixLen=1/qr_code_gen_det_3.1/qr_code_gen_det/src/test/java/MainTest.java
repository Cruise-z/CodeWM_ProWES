import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        Main.main(new String[]{});
        // Main.main should run without exceptions and side effects
    }

    @Test
    public void testRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));

        // Additional assertions to ensure the matrix is correctly rendered
        assertEquals(21 * 22, ascii.length()); // 21 lines, each line ending with '\n'
        assertTrue(ascii.contains("#####")); // Finder pattern should have black blocks represented by '#'
        assertTrue(ascii.contains(".....")); // Finder pattern should have white blocks represented by '.'
    }

    @Test
    public void testDataCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Corrupt a data bit by flipping it
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        // Corrupt a cell in the top-left finder pattern
        matrix[3][3] = !matrix[3][3];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}