import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test simply calls the main method to ensure it runs without exceptions
        Main.main(new String[]{});
        assertTrue(true, "Main method should run without exceptions");
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Validate the matrix
        assertTrue(Main.validate(matrix), "Matrix validation should pass");

        // Render to ASCII for stability
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(21 * 21 + 20, asciiRendering.length(), "ASCII rendering should be 21 lines with 21 characters each");

        // Detect payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(originalPayload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Flip a random data bit (not reserved)
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(21);
        int dataIndex = dataOrder.size() / 2;  // Middle index for flipping
        int[] dataCell = dataOrder.get(dataIndex);
        matrix[dataCell[0]][dataCell[1]] = !matrix[dataCell[0]][dataCell[1]];  // Flip the bit

        // Validate the matrix should fail
        assertFalse(Main.validate(matrix), "Matrix validation should fail after bit corruption");

        // Attempting to detect payload should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Alter a finder pattern cell
        int row = 0, col = 0;  // Top-left finder pattern center
        int offsetRow = 3, offsetCol = 3;  // Inner white ring cell
        int cellRow = row + offsetRow, cellCol = col + offsetCol;
        matrix[cellRow][cellCol] = !matrix[cellRow][cellCol];

        // Validate the matrix should fail
        assertFalse(Main.validate(matrix), "Matrix validation should fail after finder corruption");

        // Attempting to detect payload should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage());
    }

    // Nested class to access package-private methods in the same package as Main
    static class ModuleMatrix {
        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }

        static boolean isReserved(int row, int col) {
            int[] finders = {0, 7, 14};
            for (int fy : finders) {
                for (int fx : finders) {
                    if (Math.abs(fy - row) <= 7 && Math.abs(fx - col) <= 7) {
                        return true;
                    }
                }
            }
            return false;
        }
    }
}