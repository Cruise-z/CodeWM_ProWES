import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixturePayload, detectedPayload);
    }

    @Test
    public void testAsciiRenderingStability() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);
        String asciiRender = Main.renderAscii(matrix);
        assertNotNull(asciiRender);
        assertEquals(21, asciiRender.split("\n").length); // 21 lines for a 21x21 matrix
        for (String line : asciiRender.split("\n")) {
            assertEquals(21, line.length()); // Each line should have 21 characters
        }
    }

    @Test
    public void testCorruptionRejectionDataBit() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Flip one non-reserved data bit
        ModuleMatrix matrixModule = new ModuleMatrix();
        List<int[]> coordinates = matrixModule.dataCellsOrder(21);
        if (!coordinates.isEmpty()) {
            int[] coord = coordinates.get(0); // Get the first data cell
            matrix[coord[0]][coord[1]] = !matrix[coord[0]][coord[1]]; // Flip the bit

            assertFalse(Main.validate(matrix));
            assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0]; // Flip a cell in the top-left finder pattern

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}