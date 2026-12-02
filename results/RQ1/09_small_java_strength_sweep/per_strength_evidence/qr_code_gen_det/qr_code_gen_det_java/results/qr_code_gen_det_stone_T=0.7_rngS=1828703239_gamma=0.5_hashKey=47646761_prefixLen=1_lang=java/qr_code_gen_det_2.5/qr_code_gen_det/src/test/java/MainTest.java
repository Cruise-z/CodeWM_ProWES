import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main completes without exceptions or side effects.
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main threw an exception: " + e.getMessage(), e);
        }
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix), "Matrix is valid after encoding");
        assertEquals(payload, Main.detectPayload(matrix), "Decoded payload matches original");

        // Verify ASCII rendering dimensions
        String[] asciiLines = ascii.split("\n");
        assertEquals(21, asciiLines.length, "ASCII rendering has 21 lines");
        for (String line : asciiLines) {
            assertEquals(21, line.length(), "Each ASCII line has 21 characters");
        }
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit
        List<int[]> order = new ModuleMatrix().dataCellsOrder(21);
        if (!order.isEmpty()) {
            int[] firstDataCell = order.get(0);
            matrix[firstDataCell[0]][firstDataCell[1]] = !matrix[firstDataCell[0]][firstDataCell[1]];

            assertFalse(Main.validate(matrix), "Matrix is invalid after data bit flip");
            Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
            assertEquals("Invalid matrix", exception.getMessage(), "Detecting payload from invalid matrix throws IllegalArgumentException");
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        new FinderPattern().apply(matrix, 0, 0); // Apply the finder pattern again to corrupt it

        assertFalse(Main.validate(matrix), "Matrix is invalid after finder pattern alteration");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage(), "Detecting payload from invalid matrix throws IllegalArgumentException");
    }
}