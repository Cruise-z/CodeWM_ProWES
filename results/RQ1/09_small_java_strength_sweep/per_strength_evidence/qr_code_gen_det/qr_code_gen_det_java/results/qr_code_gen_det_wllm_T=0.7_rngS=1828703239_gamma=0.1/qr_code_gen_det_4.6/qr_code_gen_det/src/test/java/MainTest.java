
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Verify that Main.main() runs without exceptions or side effects.
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayloadRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertNotNull(matrix, "Matrix should not be null");

        // Verify renderAscii() produces expected output for basic input.
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII should not be null");
        assertTrue(ascii.length() > 0, "Rendered ASCII should not be empty");

        // Verify validate() confirms matrix integrity.
        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix should validate successfully");

        // Verify decode() can retrieve the original payload.
        String detectedPayload = Main.detectPayload(matrix);
        assertNotNull(detectedPayload, "Detected payload should not be null");
        assertEquals(payload, detectedPayload, "Original payload should match detected payload");
    }

    @Test
    public void testDataCellFlipRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit arbitrarily to introduce corruption.
        for (int r = 6, c = 6, i = 0; i < 4; i++, r = (r + 6) % 21, c = (c + 6) % 21) {
            if (!isReserved(r, c)) {
                matrix[r][c] = !matrix[r][c];
                // Verify validate() rejects this corrupted matrix.
                assertFalse(Main.validate(matrix), "Matrix with flipped cell should validate failed");

                // Verify decode() throws due to corruption.
                Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                    Main.detectPayload(matrix);
                });
                assertNotNull(exception, "Decoding corrupted matrix should throw");
                break;
            }
        }
    }

    @Test
    public void testFinderPatternTamperingRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Tamper with one of the finder pattern bits.
        int[][] tamperedLocations = {{3, 3}, {3, 4}, {3, 5}, {4, 3}, {4, 4}, {4, 5}, {5, 3}, {5, 4}, {5, 5}};
        for (int[] cell : tamperedLocations) {
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];
            // Verify validate() rejects this finder-pattern altered matrix.
            assertFalse(Main.validate(matrix), "Matrix with tampered finder pattern should validate failed");

            // Verify decode() throws due to altered finder pattern.
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Main.detectPayload(matrix);
            });
            assertNotNull(exception, "Decoding corrupted matrix should throw");
            // Restore the bit to check next location if applicable.
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];
        }
    }

    private boolean isReserved(int row, int col) {
        return (row >= 0 && row < 9 && col >= 0 && col < 9 ||
                row >= 12 && row < 21 && col >= 0 && col < 9 ||
                row >= 0 && row < 9 && col >= 12 && col < 21);
    }
}