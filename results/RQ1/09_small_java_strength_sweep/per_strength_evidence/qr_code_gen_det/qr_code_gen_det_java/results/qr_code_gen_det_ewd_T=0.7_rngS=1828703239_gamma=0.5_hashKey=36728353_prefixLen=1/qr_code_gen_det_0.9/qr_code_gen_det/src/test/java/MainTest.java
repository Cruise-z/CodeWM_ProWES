import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Run the main method to ensure it executes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixture, detectedPayload);

        String ascii = Main.renderAscii(matrix);
        assertTrue(ascii.matches("[.#]{21}(\\n[.#]{21}){20}"));

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid);
    }

    @Test
    public void testDataCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Flip a non-reserved data bit
        List<int[]> dataCells = ModuleMatrix.dataCellsOrder(21);
        int[] coord = dataCells.get(0); // Flip the first data bit
        matrix[coord[0]][coord[1]] = !matrix[coord[0]][coord[1]];

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Alter a finder pattern cell
        matrix[1][1] = !matrix[1][1]; // Alter a cell in the top-left finder pattern

        boolean isValid = Main.validate(matrix);
        assertFalse(isValid);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}