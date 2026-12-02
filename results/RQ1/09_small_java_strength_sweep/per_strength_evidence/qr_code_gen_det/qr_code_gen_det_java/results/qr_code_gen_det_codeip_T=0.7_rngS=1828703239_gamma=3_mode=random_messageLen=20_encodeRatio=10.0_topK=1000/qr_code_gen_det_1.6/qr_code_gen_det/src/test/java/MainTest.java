import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main completes without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        // This test checks the roundtrip encoding and decoding functionality.
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixture, detectedPayload);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        // This test flips a data bit and expects validation to fail and detection to throw.
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        assertTrue(Main.validate(matrix));

        // Flip a non-reserved data bit
        List<int[]> dataCells = ModuleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int[] coordinate = dataCells.get(0);
        matrix[coordinate[0]][coordinate[1]] = !matrix[coordinate[0]][coordinate[1]];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        // This test alters a finder pattern cell and expects validation to fail and detection to throw.
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        assertTrue(Main.validate(matrix));

        // Alter a cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}