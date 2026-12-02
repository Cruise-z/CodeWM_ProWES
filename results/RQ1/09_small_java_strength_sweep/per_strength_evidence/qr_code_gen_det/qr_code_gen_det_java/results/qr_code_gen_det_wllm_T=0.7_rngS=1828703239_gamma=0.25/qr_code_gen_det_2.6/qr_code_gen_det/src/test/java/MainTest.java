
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
        assertEquals(payload, detectedPayload, "Roundtrip encode and detect should return the original payload");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String expectedAscii = 
            "...###...#############.......................\n" +
            "...###...#############.......................\n" +
            "...###...#############.......................\n" +
            "#############..............................\n" +
            "#############..............................\n" +
            "#############..............................\n" +
            "...........................................\n" +
            "...........................................\n" +
            "...........................................\n" +
            "...........................................\n" +
            "...........................................\n" +
            "...........................................\n" +
            ".............###...........................\n" +
            ".............###...........................\n" +
            ".............###...........................\n" +
            ".............###...........................\n" +
            ".............###...........................\n" +
            ".............###...........................\n" +
            "..............................###..........\n" +
            "..............................###..........\n" +
            "..............................###..........\n";
        assertEquals(expectedAscii, ascii, "ASCII rendering should match expected output");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit
        for (int y = 0; y < Main.ModuleMatrix.MATRIX_SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.MATRIX_SIZE; x++) {
                if (!Main.FinderPattern.isInZone(x, y, 0, 0) &&
                    !Main.FinderPattern.isInZone(x, y, 0, Main.ModuleMatrix.MATRIX_SIZE - Main.FinderPattern.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE) &&
                    !Main.FinderPattern.isInZone(x, y, Main.ModuleMatrix.MATRIX_SIZE - Main.FinderPattern.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE, 0)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix with corrupted data bit should fail validation");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Matrix with corrupted data bit should throw IllegalArgumentException on detect");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter a finder pattern cell
        for (int y = 0; y < Main.FinderPattern.FINDER_SIZE; y++) {
            for (int x = 0; x < Main.FinderPattern.FINDER_SIZE; x++) {
                matrix[y][x] = !matrix[y][x];
                break;
            }
        }

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should fail validation");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Matrix with corrupted finder pattern should throw IllegalArgumentException on detect");
    }
}