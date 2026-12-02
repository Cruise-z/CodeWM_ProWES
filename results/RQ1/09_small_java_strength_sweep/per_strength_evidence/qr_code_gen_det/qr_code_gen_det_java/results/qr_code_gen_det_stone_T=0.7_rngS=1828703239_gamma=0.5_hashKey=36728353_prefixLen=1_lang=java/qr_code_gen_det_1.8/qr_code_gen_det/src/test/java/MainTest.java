import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure main does not throw any exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        
        assertNotNull(matrix);
        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);
        
        assertNotNull(asciiRender);
        assertEquals(21, asciiRender.split("\n").length);
    }

    @Test
    public void testValidateAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testCorruptionRejection_DataBit() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (!ModuleMatrix.isReservedCell(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    assertFalse(Main.validate(matrix));
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Flip it back to original state
                    matrix[row][col] = !matrix[row][col];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection_FinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        FinderPattern finderPattern = new FinderPattern();
        
        // Alter one cell in the top-left finder pattern
        for (int row = 0; row < FinderPattern.SIZE; row++) {
            for (int col = 0; col < FinderPattern.SIZE; col++) {
                matrix[row][col] = !matrix[row][col];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Flip it back to original state
                matrix[row][col] = !matrix[row][col];
            }
        }
        
        // Alter one cell in the top-right finder pattern
        for (int row = 0; row < FinderPattern.SIZE; row++) {
            for (int col = ModuleMatrix.SIZE - FinderPattern.SIZE; col < ModuleMatrix.SIZE; col++) {
                matrix[row][col] = !matrix[row][col];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Flip it back to original state
                matrix[row][col] = !matrix[row][col];
            }
        }
        
        // Alter one cell in the bottom-left finder pattern
        for (int row = ModuleMatrix.SIZE - FinderPattern.SIZE; row < ModuleMatrix.SIZE; row++) {
            for (int col = 0; col < FinderPattern.SIZE; col++) {
                matrix[row][col] = !matrix[row][col];
                assertFalse(Main.validate(matrix));
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Flip it back to original state
                matrix[row][col] = !matrix[row][col];
            }
        }
    }
}