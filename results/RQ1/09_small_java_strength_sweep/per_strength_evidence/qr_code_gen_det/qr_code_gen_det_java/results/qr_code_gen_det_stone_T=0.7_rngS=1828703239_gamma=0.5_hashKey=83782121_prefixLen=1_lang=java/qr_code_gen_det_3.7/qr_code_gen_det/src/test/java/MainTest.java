import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod() {
        Main.main(new String[]{});
        // Since the main method does not cause any observable side effects, this test only verifies that it completes successfully.
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testCorruptionRejection_DataCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a data cell
        matrix[2][2] = !matrix[2][2];
        
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testCorruptionRejection_FinderCell() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Corrupt a cell within the top-left finder pattern
        matrix[2][2] = !matrix[2][2];
        
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        String asciiOutput = Main.renderAscii(matrix);
        
        assertNotNull(asciiOutput);
        assertEquals(21, asciiOutput.split("\n").length); // 21 lines for a 21x21 matrix
    }
}