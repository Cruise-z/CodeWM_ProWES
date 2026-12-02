import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMain_SmokeRun_ReturnsNormally() {
        Main.main(new String[]{});
    }

    @Test
    void testRoundTrip_EncoderDecoder_ReturnOriginalPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
        assertEquals(21, matrix.length);
        assertEquals(21, matrix[0].length);

        String asciiOutput = Main.renderAscii(matrix);
        String[] lines = asciiOutput.split("\n");
        assertEquals(21, lines.length);
    }

    @Test
    void testCorruption_RejectsModifiedDataBit() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));

        // Modify a data bit in the matrix
        ModuleMatrix moduleMatrix = new ModuleMatrix(Main.MATRIX_SIZE);
        List<int[]> dataCells = moduleMatrix.dataCellsOrder();
        if (!dataCells.isEmpty()) {
            int[] dataCell = dataCells.get(0); // Choose any data cell
            matrix[dataCell[0]][dataCell[1]] = !matrix[dataCell[0]][dataCell[1]]; // Flip bit

            assertFalse(Main.validate(matrix));
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Main.detectPayload(matrix);
            });

            assertTrue(exception.getMessage().contains("Invalid QR matrix") || 
                       exception.getMessage().contains("Checksum mismatch"));
        }
    }

    @Test
    void testCorruption_RejectsModifiedFinderPattern() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));

        // Modify a cell within one of the finder patterns (TL corner for example)
        matrix[FinderPattern.QUIT_ZONE_SIZE + 1][FinderPattern.QUIT_ZONE_SIZE + 1] = 
            !matrix[FinderPattern.QUIT_ZONE_SIZE + 1][FinderPattern.QUIT_ZONE_SIZE + 1];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertTrue(exception.getMessage().contains("Invalid QR matrix"));
    }
}