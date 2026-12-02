import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test ensures that Main.main runs without throwing exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "WORLD";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, ascii.split("\n").length);
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit (assuming the first data bit is not in a reserved area)
        ModuleMatrix matrixModule = new ModuleMatrix();
        List<int[]> dataCells = matrixModule.dataCellsOrder(ModuleMatrix.SIZE);
        int[] firstDataCell = dataCells.get(0);
        matrix[firstDataCell[0]][firstDataCell[1]] = !matrix[firstDataCell[0]][firstDataCell[1]];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "QR";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell (top-left corner)
        matrix[2][2] = !matrix[2][2]; // Modify a cell within the top-left finder pattern

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}