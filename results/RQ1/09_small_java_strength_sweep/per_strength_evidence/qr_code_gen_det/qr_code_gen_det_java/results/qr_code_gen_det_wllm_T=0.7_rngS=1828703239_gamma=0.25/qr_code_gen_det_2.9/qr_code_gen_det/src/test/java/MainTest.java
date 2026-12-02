
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and ensure it completes successfully without exceptions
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
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testAsciiRendering() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);

        // Check dimensions
        String[] lines = ascii.split("\n");
        assertEquals(Main.ModuleMatrix.SIZE, lines.length);
        for (String line : lines) {
            assertEquals(Main.ModuleMatrix.SIZE, line.length());
        }

        // Check that the ASCII representation only contains '#' and '.' characters
        for (char c : ascii.toCharArray()) {
            assertTrue(c == '#' || c == '.' || c == '\n');
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random data bit in the matrix
        Main.ModuleMatrix mm = new Main.ModuleMatrix();
        List<int[]> order = mm.dataCellsOrder(Main.ModuleMatrix.SIZE);
        if (!order.isEmpty()) {
            int[] pos = order.get(0); // Choose the first data bit
            matrix[pos[1]][pos[0]] = !matrix[pos[1]][pos[0]];

            assertFalse(Main.validate(matrix));
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Main.detectPayload(matrix);
            });
            assertNotNull(exception.getMessage());
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        Main.FinderPattern fp = new Main.FinderPattern();
        List<int[]> quietZone = fp.quietZoneCells(0, 0);
        if (!quietZone.isEmpty()) {
            int[] pos = quietZone.get(0); // Choose the first quiet zone cell
            matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];

            assertFalse(Main.validate(matrix));
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Main.detectPayload(matrix);
            });
            assertNotNull(exception.getMessage());
        }
    }
}