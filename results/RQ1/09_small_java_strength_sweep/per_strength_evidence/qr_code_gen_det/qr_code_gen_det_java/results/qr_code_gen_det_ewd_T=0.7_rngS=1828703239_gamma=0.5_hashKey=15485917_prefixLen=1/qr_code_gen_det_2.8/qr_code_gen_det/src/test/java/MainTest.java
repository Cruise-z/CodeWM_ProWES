import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main.main asserts correctness internally, we just need to ensure it completes successfully
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixturePayload, detectedPayload);

        // Verify ASCII rendering for stability and dimensions
        String asciiRepresentation = Main.renderAscii(matrix);
        assertNotNull(asciiRepresentation);
        assertEquals(21, asciiRepresentation.split("\n").length); // 21 rows
        for (String line : asciiRepresentation.split("\n")) {
            assertEquals(21, line.length()); // Each row has 21 characters
        }
    }

    @Test
    public void testCorruptionRejection_dataCell() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Flip one non-reserved data bit
        for (int[] coord : findFirstNonReservedDataCell(matrix)) {
            matrix[coord[0]][coord[1]] = !matrix[coord[0]][coord[1]];
            break; // Flip only one bit for the test
        }

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    private int[] findFirstNonReservedDataCell(boolean[][] matrix) {
        ModuleMatrix mm = new ModuleMatrix();
        List<int[]> coordinates = mm.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);

        for (int[] coord : coordinates) {
            if (!mm.isReserved(coord)) {
                return coord;
            }
        }

        throw new AssertionError("Could not find a non-reserved data cell");
    }
}