
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Verify that Main.main() runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        // Encode a sample payload and then decode it to verify roundtrip correctness
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testRenderAscii() {
        // Encode a sample payload, render it to ASCII, and verify the output structure
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length); // 21 lines for 21x21 matrix
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length()); // Each line should be 21 characters long
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        // Encode a sample payload, corrupt a data cell, and verify that validation fails and payload detection throws an exception
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Find a data cell to corrupt
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(21);
        int[] cellToCorrupt = dataCells.get(5); // Example cell to corrupt
        
        // Flip the bit in the selected cell
        matrix[cellToCorrupt[0]][cellToCorrupt[1]] = !matrix[cellToCorrupt[0]][cellToCorrupt[1]];
        
        // Verify that matrix validation fails
        assertFalse(Main.validate(matrix));
        
        // Verify that payload detection throws an IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        // Encode a sample payload, corrupt a finder pattern cell, and verify that validation fails and payload detection throws an exception
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Example coordinate of a cell in the top-left finder pattern to corrupt
        int rowToCorrupt = 4;
        int colToCorrupt = 4;
        
        // Flip the bit in the selected cell
        matrix[rowToCorrupt][colToCorrupt] = !matrix[rowToCorrupt][colToCorrupt];
        
        // Verify that matrix validation fails
        assertFalse(Main.validate(matrix));
        
        // Verify that payload detection throws an IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}