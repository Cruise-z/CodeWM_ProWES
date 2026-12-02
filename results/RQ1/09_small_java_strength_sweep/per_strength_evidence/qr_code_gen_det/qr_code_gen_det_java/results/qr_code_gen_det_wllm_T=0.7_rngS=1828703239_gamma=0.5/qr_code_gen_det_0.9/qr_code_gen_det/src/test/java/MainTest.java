import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method to ensure it runs without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        // Validate the matrix
        assertTrue(Main.validate(matrix));

        // Render ASCII and check the dimensions
        String renderedAscii = Main.renderAscii(matrix);
        String[] lines = renderedAscii.split("\n");
        assertEquals(Main.MATRIX_SIZE, lines.length);
        for (String line : lines) {
            assertEquals(Main.MATRIX_SIZE, line.length());
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(Main.MATRIX_SIZE);
        for (int[] cell : dataCells) {
            if (!moduleMatrix.isReserved(cell[0], cell[1])) {
                matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];
                break;
            }
        }

        // Validate should fail
        assertFalse(Main.validate(matrix));

        // Detection should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        // Validate should fail
        assertFalse(Main.validate(matrix));

        // Detection should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }
}