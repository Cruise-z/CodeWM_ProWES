import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMainSmoke() {
        // Run main to ensure it does not throw any exceptions and returns normally
        Main.main(new String[]{});
    }

    @Test
    void testEncodeToMatrixAndRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertTrue(isValid, "Encoded matrix should be valid.");
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload.");
        assertEquals(21, asciiRender.split("\n").length, "ASCII render should have 21 lines for 21x21 matrix.");
    }

    @Test
    void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit (ensure it's not a reserved bit)
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(Main.MATRIX_SIZE);
        int[] firstDataCell = dataCells.get(0);
        matrix[firstDataCell[0]][firstDataCell[1]] = !matrix[firstDataCell[0]][firstDataCell[1]];

        assertFalse(Main.validate(matrix), "Corrupted matrix should fail validation.");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertTrue(exception.getMessage().contains("Matrix is invalid"), "Detect payload should throw for corrupted matrix.");
    }

    @Test
    void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter one cell of the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should fail validation.");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertTrue(exception.getMessage().contains("Matrix is invalid"), "Detect payload should throw for matrix with corrupted finder pattern.");
    }
}