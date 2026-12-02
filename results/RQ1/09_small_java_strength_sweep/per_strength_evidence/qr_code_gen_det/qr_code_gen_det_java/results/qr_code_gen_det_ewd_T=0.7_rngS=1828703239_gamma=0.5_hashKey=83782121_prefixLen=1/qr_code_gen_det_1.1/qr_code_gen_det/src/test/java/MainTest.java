import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedAscii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        
        assertEquals(payload, detectedPayload, "Detected payload should match the original");
        assertEquals(21, matrix.length, "Matrix height should be 21");
        assertEquals(21, matrix[0].length, "Matrix width should be 21");
        assertEquals(21 * 21, renderedAscii.split("\n").length, "Rendered ASCII should have 21 lines");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit (assuming we know the position of a data bit)
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!ModuleMatrix.isReserved(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    break;
                }
            }
        }
        
        assertFalse(Main.validate(matrix), "Matrix should be invalid after data bit corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid header or checksum", exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a finder pattern bit (top-left corner)
        matrix[2][2] = !matrix[2][2];
        
        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder pattern corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid finder patterns or quiet zones", exception.getMessage());
    }
}