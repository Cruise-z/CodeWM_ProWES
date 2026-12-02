import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without throwing exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Payload should match after encoding and detecting");

        String asciiRendering = Main.renderAscii(matrix);
        assertTrue(asciiRendering.matches("[.#]\\n([.#]{21}\\n){20}"), "ASCII rendering should match 21x21 grid");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit in the matrix
        for (int row = 0; row < 21; row++) {
            for (int col = 0; col < 21; col++) {
                if (!ModuleMatrix.isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Corrupted matrix should throw exception on detection");
                    matrix[row][col] = !matrix[row][col]; // Flip back to original state
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[i][j] = !matrix[i][j]; // Alter top-left finder pattern
                assertFalse(Main.validate(matrix), "Altered matrix should fail validation");
                matrix[i][j] = !matrix[i][j]; // Flip back to original state

                matrix[i][21 - 7 + j] = !matrix[i][21 - 7 + j]; // Alter top-right finder pattern
                assertFalse(Main.validate(matrix), "Altered matrix should fail validation");
                matrix[i][21 - 7 + j] = !matrix[i][21 - 7 + j]; // Flip back to original state

                matrix[21 - 7 + i][j] = !matrix[21 - 7 + i][j]; // Alter bottom-left finder pattern
                assertFalse(Main.validate(matrix), "Altered matrix should fail validation");
                matrix[21 - 7 + i][j] = !matrix[21 - 7 + i][j]; // Flip back to original state
            }
        }
    }

    private static class ModuleMatrix {
        private static boolean isReserved(int row, int col) {
            return (row < 8 && col < 8) || (row < 8 && col >= 14) || (row >= 14 && col < 8);
        }
    }
}