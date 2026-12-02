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
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertTrue(isValid, "Matrix should be valid");
        assertEquals(payload, detectedPayload, "Detected payload should match the original");
        assertEquals(21, asciiRender.split("\n").length, "ASCII render should have 21 lines");
        assertTrue(asciiRender.contains("#"), "ASCII render should contain black cells");
        assertTrue(asciiRender.contains("."), "ASCII render should contain white cells");
    }

    @Test
    void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int dataSize = 8 * (payload.length() + 2); // 8 bits per byte, header + payload + checksum

        // Flip one data bit
        List<int[]> dataCells = ModuleMatrix.dataCellsOrder(matrix.length);
        int[] cellToFlip = dataCells.get(dataSize / 2); // Flip a bit in the middle of the data
        matrix[cellToFlip[0]][cellToFlip[1]] = !matrix[cellToFlip[0]][cellToFlip[1]];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after bit flip");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception should have a message");
    }

    @Test
    void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        int finderRow = 3; // Center of the top-left finder pattern
        int finderCol = 3;
        matrix[finderRow][finderCol] = !matrix[finderRow][finderCol];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder pattern alteration");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception should have a message");
    }
}