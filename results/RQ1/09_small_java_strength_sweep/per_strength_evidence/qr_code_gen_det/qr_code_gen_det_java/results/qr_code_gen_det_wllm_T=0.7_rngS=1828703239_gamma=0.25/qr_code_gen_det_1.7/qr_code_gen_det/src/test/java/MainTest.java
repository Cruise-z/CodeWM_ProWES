
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and ensure it returns without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Check the dimensions and characters of the ASCII representation
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length, "There should be 21 lines in the ASCII representation");

        for (String line : lines) {
            assertEquals(21, line.length(), "Each line should have 21 characters");
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Characters should be either '#' or '.'");
            }
        }
    }

    @Test
    public void testValidateWithCorruptedDataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one non-reserved data bit
        for (int y = 0; y < 21; y++) {
            for (int x = 0; x < 21; x++) {
                if (!isReserved(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix), "Matrix should be invalid after corrupting a data bit");
                    matrix[y][x] = !matrix[y][x]; // Restore the bit
                }
            }
        }
    }

    @Test
    public void testValidateWithCorruptedFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one cell in the top-left finder pattern
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix), "Matrix should be invalid after corrupting a finder pattern");
                matrix[y][x] = !matrix[y][x]; // Restore the bit
            }
        }
    }

    private boolean isReserved(int x, int y) {
        return (x < 8 && y < 8) || (x > 12 && y < 8) || (x < 8 && y > 12);
    }
}