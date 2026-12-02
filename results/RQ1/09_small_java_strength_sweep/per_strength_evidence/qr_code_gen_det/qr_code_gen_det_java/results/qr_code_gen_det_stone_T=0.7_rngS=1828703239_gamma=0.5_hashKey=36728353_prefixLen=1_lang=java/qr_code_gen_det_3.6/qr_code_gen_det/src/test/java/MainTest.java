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

        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit
        List<int[]> cells = ModuleMatrix.dataCellsOrder(21);
        int index = 0;
        while (ModuleMatrix.reserved(cells.get(index)[0], cells.get(index)[1])) {
            index++;
        }
        int[] pos = cells.get(index);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }

    @Test
    void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one finder pattern cell
        FinderPattern.apply(matrix, 0, 0);
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }
}