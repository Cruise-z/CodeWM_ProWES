import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMainSmokeRun() {
        // Ensure Main.main runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        
        // Check ASCII rendering size and content
        assertEquals(21 * 22, asciiRender.length()); // 21 lines with newline after each
        assertTrue(asciiRender.contains("HELLO"), "ASCII render should contain the payload");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Encoded matrix should be valid");

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Decoded payload should match the original");
    }

    @Test
    void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit
        List<int[]> dataCells = ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        int[] firstDataCell = dataCells.get(0);
        matrix[firstDataCell[0]][firstDataCell[1]] = !matrix[firstDataCell[0]][firstDataCell[1]];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix should be invalid after data bit flip");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Decoding invalid matrix should throw IllegalArgumentException");
    }

    @Test
    void testFinderCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one finder pattern cell
        FinderPattern.apply(matrix, 3, 3);

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Matrix should be invalid after finder pattern alteration");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Decoding invalid matrix should throw IllegalArgumentException");
    }
}