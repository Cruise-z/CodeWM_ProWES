import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main() runs without exceptions
        Main.main(new String[0]);
        assertTrue(true, "Main.main() should run successfully without exceptions");
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(originalPayload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Flip a non-reserved data bit
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(matrix.length);
        int[] firstDataCell = dataOrder.get(0);
        matrix[firstDataCell[0]][firstDataCell[1]] = !matrix[firstDataCell[0]][firstDataCell[1]];

        assertFalse(Main.validate(matrix), "Matrix with corrupted data bit should fail validation");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Checksum mismatch", exception.getMessage(), "Decoding corrupted matrix should throw IllegalArgumentException with checksum error");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Alter a finder pattern cell
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should fail validation");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage(), "Decoding corrupted matrix should throw IllegalArgumentException with validation error");
    }
}