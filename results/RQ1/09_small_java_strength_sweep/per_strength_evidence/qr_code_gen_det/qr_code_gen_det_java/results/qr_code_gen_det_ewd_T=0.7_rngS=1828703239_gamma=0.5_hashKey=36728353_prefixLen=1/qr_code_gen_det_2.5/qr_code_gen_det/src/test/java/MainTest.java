import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMainSmokeRun() {
        // Ensure that main does not throw any exceptions and returns without errors
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRepresentation = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        assertTrue(Arrays.stream(matrix).allMatch(row -> row.length == 21));
        assertTrue(isValid, "Matrix should be valid after encoding");
        assertEquals(payload, detectedPayload, "Decoded payload should match the original");
        assertFalse(asciiRepresentation.isEmpty(), "ASCII representation should not be empty");
        assertTrue(asciiRepresentation.matches("[#.]+(\\n[#.]+)*"), "ASCII representation should only contain '#' and '.' separated by '\\n'");
    }

    @Test
    void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip one data bit in the matrix
        int flippedRow = 8;
        int flippedCol = 8;
        while (Main.FinderPattern.quietZoneCells(flippedRow, flippedCol).stream().anyMatch(cell -> 
            cell[0] == flippedRow && cell[1] == flippedCol)) {
            flippedRow++;
            if (flippedRow >= 21) {
                flippedRow = 0;
                flippedCol++;
            }
        }
        matrix[flippedRow][flippedCol] = !matrix[flippedRow][flippedCol];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after bit flipping");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter one cell in one of the finder patterns
        int alteredRow = 3;
        int alteredCol = 3;
        matrix[alteredRow][alteredCol] = !matrix[alteredRow][alteredCol];

        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder alteration");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage());
    }
}