import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure main runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);
        assertTrue(Main.validate(matrix));
        assertEquals(fixturePayload, Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRenderingStability() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);
        String asciiRender = Main.renderAscii(matrix);
        assertEquals(21, asciiRender.split("\n").length);
        for (String line : asciiRender.split("\n")) {
            assertEquals(21, line.length());
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.');
            }
        }
    }

    @Test
    public void testCorruptionRejection() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);
        assertTrue(Main.validate(matrix));

        // Flip a data bit
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);
        assertTrue(Main.validate(matrix));

        // Alter a finder pattern cell
        matrix[3][3] = !matrix[3][3];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}