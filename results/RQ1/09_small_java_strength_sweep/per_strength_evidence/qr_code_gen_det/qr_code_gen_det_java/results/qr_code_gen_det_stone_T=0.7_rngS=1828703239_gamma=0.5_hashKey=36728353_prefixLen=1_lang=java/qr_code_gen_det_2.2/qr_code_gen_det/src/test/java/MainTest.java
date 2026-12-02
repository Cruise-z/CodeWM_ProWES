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
        assertTrue(asciiRender.endsWith("\n"), "ASCII rendering should end with a newline");
        String[] lines = asciiRender.split("\n");
        assertEquals(21, lines.length, "ASCII rendering should have 21 lines");
        for (String line : lines) {
            assertEquals(21, line.length(), "Each ASCII line should have 21 characters");
        }

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Encoded matrix should be valid");

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match the original");
    }

    @Test
    void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit
        List<int[]> dataCells = ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        if (!dataCells.isEmpty()) {
            int[] firstDataCell = dataCells.get(0);
            matrix[firstDataCell[0]][firstDataCell[1]] = !matrix[firstDataCell[0]][firstDataCell[1]];

            boolean isValid = Main.validate(matrix);
            assertFalse(isValid, "Modified matrix should be invalid");

            assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                    "Decoding modified matrix should throw IllegalArgumentException");
        }
    }

    @Test
    void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one finder pattern cell
        FinderPattern.apply(matrix, 3, 3); // Reapply finder pattern to corrupt it

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid, "Modified matrix should be invalid");

        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                "Decoding modified matrix should throw IllegalArgumentException");
    }
}