
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Ensures that the main method runs without exceptions or side effects.
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(qrMatrix);

        assertEquals(payload, detectedPayload, "Original payload must be equal to detected payload");
    }

    @Test
    public void testRenderAscii() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(qrMatrix);

        assertNotNull(ascii, "Rendered ASCII must not be null");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII must have 21 lines");
    }

    @Test
    public void testDataOverflow() {
        // Generate a payload that is too large to fit in the matrix
        StringBuilder largePayloadBuilder = new StringBuilder();
        for (int i = 0; i < 256; i++) {
            largePayloadBuilder.append("A");
        }
        String largePayload = largePayloadBuilder.toString();

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.encodeToMatrix(largePayload);
        });

        assertNotNull(exception, "Exception must be thrown for data overflow");
        assertEquals("Data overflow", exception.getMessage(), "Correct exception message for data overflow");
    }

    @Test
    public void testDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);

        // Flip a random valid data bit
        ModuleMatrix matrix = new ModuleMatrix();
        List<int[]> dataCells = matrix.dataCellsOrder(21);
        int[] cellToFlip = dataCells.get(0);
        qrMatrix[cellToFlip[0]][cellToFlip[1]] = !qrMatrix[cellToFlip[0]][cellToFlip[1]];

        assertFalse(Main.validate(qrMatrix), "Matrix with corrupt data bit must be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(qrMatrix);
        });

        assertNotNull(exception, "Exception must be thrown for invalid matrix");
        assertEquals("Invalid matrix", exception.getMessage(), "Correct exception message for invalid matrix");
    }

    @Test
    public void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);

        // Alter a random cell in a finder pattern
        FinderPattern.finderPatternAltered(qrMatrix);

        assertFalse(Main.validate(qrMatrix), "Matrix with corrupt finder pattern must be invalid");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(qrMatrix);
        });

        assertNotNull(exception, "Exception must be thrown for invalid matrix");
        assertEquals("Invalid matrix", exception.getMessage(), "Correct exception message for invalid matrix");
    }

    // Helper method to simulate finder pattern alteration
    private static class FinderPattern {
        public static void finderPatternAltered(boolean[][] m) {
            for (int r : new int[]{0, 14}) {
                for (int c : new int[]{0, 14}) {
                    // Alter a random cell in the finder pattern
                    m[r + 3][c + 3] = !m[r + 3][c + 3];
                }
            }
            // Alter a random cell in the alignment pattern in the center
            m[7][7] = !m[7][7];
        }
    }
}