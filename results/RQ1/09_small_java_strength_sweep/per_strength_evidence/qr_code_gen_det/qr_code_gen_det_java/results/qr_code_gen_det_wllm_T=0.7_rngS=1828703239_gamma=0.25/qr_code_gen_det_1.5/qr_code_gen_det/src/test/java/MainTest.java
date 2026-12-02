import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Payload should match after encode and detect");
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "WORLD";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String[] lines = ascii.split("\n");
        assertEquals(Main.MATRIX_SIZE, lines.length, "Rendered ASCII should have correct number of lines");
        for (String line : lines) {
            assertEquals(Main.MATRIX_SIZE, line.length(), "Each line should have correct number of characters");
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Characters should be either '#' or '.'");
            }
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit
        List<int[]> dataCells = new ModuleMatrix().dataCellsOrder(Main.MATRIX_SIZE);
        if (!dataCells.isEmpty()) {
            int[] cellToFlip = dataCells.get(0);
            matrix[cellToFlip[0]][cellToFlip[1]] = !matrix[cellToFlip[0]][cellToFlip[1]];
            
            assertFalse(Main.validate(matrix), "Matrix should be invalid after data corruption");
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Main.detectPayload(matrix);
            });
            assertEquals("Invalid matrix", exception.getMessage(), "Detect should throw IllegalArgumentException for invalid matrix");
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "QR";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter a finder pattern cell
        int[] topLeftFinderPosition = new ModuleMatrix().getFinderPositions().get(0);
        matrix[topLeftFinderPosition[0] + 1][topLeftFinderPosition[1] + 1] = !matrix[topLeftFinderPosition[0] + 1][topLeftFinderPosition[1] + 1];
        
        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Detect should throw IllegalArgumentException for invalid matrix");
    }
}