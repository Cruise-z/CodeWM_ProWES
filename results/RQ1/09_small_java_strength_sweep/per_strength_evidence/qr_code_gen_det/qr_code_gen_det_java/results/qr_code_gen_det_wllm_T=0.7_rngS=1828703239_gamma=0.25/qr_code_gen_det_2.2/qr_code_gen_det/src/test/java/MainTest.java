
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
        assertEquals(payload, detectedPayload, "Roundtrip encode/detect should return the original payload");
        assertTrue(Main.validate(matrix), "Matrix validation should pass after encoding");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String expectedAscii = 
            "###############.......\n" +
            "#.....#.....#.....#...\n" +
            "#.....#.....#.....#...\n" +
            "#.....#.....#.....#...\n" +
            "###############.......\n" +
            "......................\n" +
            "......................\n" +
            "......................\n" +
            "...#..................\n" +
            "...#..................\n" +
            "...#..................\n" +
            "......................\n" +
            "......................\n" +
            "......................\n" +
            "###############.......\n" +
            "#.....#.....#.....#...\n" +
            "#.....#.....#.....#...\n" +
            "#.....#.....#.....#...\n" +
            ".............#........\n" +
            ".............#........\n" +
            ".............#........\n";
        assertEquals(expectedAscii, ascii, "ASCII rendering should match expected output");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit
        matrix[2][2] = !matrix[2][2];
        
        assertFalse(Main.validate(matrix), "Matrix validation should fail after data bit corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detect payload should throw IllegalArgumentException after data bit corruption");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];
        
        assertFalse(Main.validate(matrix), "Matrix validation should fail after finder pattern corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "Detect payload should throw IllegalArgumentException after finder pattern corruption");
    }
}