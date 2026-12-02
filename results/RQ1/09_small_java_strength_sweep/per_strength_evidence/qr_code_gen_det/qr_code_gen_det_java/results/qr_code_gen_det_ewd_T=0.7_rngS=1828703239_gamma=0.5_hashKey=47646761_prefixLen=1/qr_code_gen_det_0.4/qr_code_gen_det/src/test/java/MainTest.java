import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main does not throw any exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRender = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length, "Matrix height should be 21");
        assertEquals(21, matrix[0].length, "Matrix width should be 21");
        assertTrue(isValid, "Matrix should be valid after encoding and decoding");
        assertEquals(payload, detectedPayload, "Decoded payload should match the original");

        // Ensure ASCII rendering is consistent
        assertEquals(21, asciiRender.split("\n").length, "ASCII rendering should have 21 lines");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit (avoiding reserved cells)
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix), "Matrix should be invalid after data bit flip");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                            "Detect payload should throw exception on invalid matrix");
                    // Revert the change to test other bits
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                matrix[0 + i][0 + j] = !matrix[0 + i][0 + j];
                assertFalse(Main.validate(matrix), "Matrix should be invalid after altering top-left finder");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                        "Detect payload should throw exception on invalid matrix");
                // Revert the change to test other bits
                matrix[0 + i][0 + j] = !matrix[0 + i][0 + j];

                matrix[0 + i][14 + j] = !matrix[0 + i][14 + j];
                assertFalse(Main.validate(matrix), "Matrix should be invalid after altering top-right finder");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                        "Detect payload should throw exception on invalid matrix");
                // Revert the change to test other bits
                matrix[0 + i][14 + j] = !matrix[0 + i][14 + j];

                matrix[14 + i][0 + j] = !matrix[14 + i][0 + j];
                assertFalse(Main.validate(matrix), "Matrix should be invalid after altering bottom-left finder");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                        "Detect payload should throw exception on invalid matrix");
                // Revert the change to test other bits
                matrix[14 + i][0 + j] = !matrix[14 + i][0 + j];
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col > 12) || (row > 12 && col < 8);
    }
}