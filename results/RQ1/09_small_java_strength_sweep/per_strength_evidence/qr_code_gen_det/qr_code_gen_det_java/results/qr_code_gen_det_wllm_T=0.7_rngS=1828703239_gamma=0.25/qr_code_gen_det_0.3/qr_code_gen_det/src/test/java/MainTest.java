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
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String expectedAscii =
                "###########..............\n" +
                "#.......#..#..............\n" +
                "#.......#..#..............\n" +
                "#.......#..#..............\n" +
                "###########..............\n" +
                "#.........................\n" +
                "#.........................\n" +
                "#.........................\n" +
                "#.........................\n" +
                "#.........................\n" +
                "#.........................\n" +
                "#.........................\n" +
                "###########..............\n" +
                "#.......#.................\n" +
                "#.......#.................\n" +
                "#.......#.................\n" +
                "#.........................\n" +
                "#.........................\n" +
                "#.........................\n" +
                "#.........................\n" +
                "#.........................\n" +
                "#.........................\n" +
                "...........................\n";
        assertEquals(expectedAscii, ascii);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one non-reserved data bit
        matrix[8][8] = !matrix[8][8];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}