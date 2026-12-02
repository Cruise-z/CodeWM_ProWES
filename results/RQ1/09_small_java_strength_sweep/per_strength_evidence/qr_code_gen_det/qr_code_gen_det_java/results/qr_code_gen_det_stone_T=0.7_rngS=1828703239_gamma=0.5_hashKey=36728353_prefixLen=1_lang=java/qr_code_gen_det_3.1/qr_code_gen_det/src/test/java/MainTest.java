import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMain() {
        // Run main to ensure it executes without errors
        Main.main(new String[]{});
    }

    @Test
    void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertNotNull(matrix);
        assertTrue(Validator.checkFindersAndQuietZones(matrix));

        String asciiRender = Main.renderAscii(matrix);
        String expectedAscii = 
            "...###...###...###...\n" +
            "...###...###...###...\n" +
            "...###...###...###...\n" +
            "###............###...\n" +
            "###............###...\n" +
            "###............###...\n" +
            "...###...###...###...\n" +
            "...###...###...###...\n" +
            "...###...###...###...\n" +
            ".....................\n" +
            ".....................\n" +
            ".....................\n" +
            "...###...###.........\n" +
            "...###...###.........\n" +
            "...###...###.........\n" +
            ".....................\n" +
            ".....................\n" +
            ".....................\n" +
            "..........###........\n" +
            "..........###........\n" +
            "..........###........\n";

        assertEquals(expectedAscii, asciiRender);
    }

    @Test
    void testValidateAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));

        // Flip one data bit
        int row = 5; // Example data cell row
        int col = 5; // Example data cell column
        matrix[row][col] = !matrix[row][col];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }

    @Test
    void testFinderCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));

        // Alter one finder cell
        int row = 3; // Example finder cell row in top-left finder
        int col = 3; // Example finder cell column in top-left finder
        matrix[row][col] = !matrix[row][col];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("Invalid matrix"));
    }
}