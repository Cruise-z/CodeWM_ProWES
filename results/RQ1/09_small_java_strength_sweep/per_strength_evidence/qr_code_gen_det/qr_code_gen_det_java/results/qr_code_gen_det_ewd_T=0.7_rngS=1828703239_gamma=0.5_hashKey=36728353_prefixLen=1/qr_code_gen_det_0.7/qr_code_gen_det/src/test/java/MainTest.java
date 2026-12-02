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
        assertTrue(ascii.matches("[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n[.#]{21}\\n"));
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Flip a data bit
        List<int[]> dataCells = ModuleMatrix.dataCellsOrder(21);
        if (!dataCells.isEmpty()) {
            int[] cell = dataCells.get(0);
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];

            assertFalse(Main.validate(matrix));
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Main.detectPayload(matrix);
            });
            assertNotNull(exception.getMessage());
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);

        // Alter a finder pattern cell
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}