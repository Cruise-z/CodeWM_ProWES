import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testSmokeRun() {
        // Run main to ensure it does not throw any exceptions
        Main.main(new String[]{});
    }

    @Test
    void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        String ascii = Main.renderAscii(matrix);
        assertTrue(ascii.matches("[#.]{21}(\n[#.]{21}){20}"));
        assertTrue(ascii.endsWith("\n"));

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid);

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit
        List<int[]> cells = ModuleMatrix.dataCellsOrder(21);
        int[] pos = cells.get(0);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];
        
        boolean isValid = Main.validate(matrix);
        assertFalse(isValid);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().equals("Invalid matrix"));
    }

    @Test
    void testFinderCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one corner of the top-left finder pattern
        int finderX = 0;
        int finderY = 0;
        matrix[finderX][finderY] = !matrix[finderX][finderY];
        
        boolean isValid = Main.validate(matrix);
        assertFalse(isValid);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().equals("Invalid matrix"));
    }
}