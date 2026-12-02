
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod_smokeRun() {
        // Call the main method and ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload_roundtrip() {
        // Encode a payload and immediately decode it; verify the result matches the original payload
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload must match the original payload after encode and decode cycle.");
    }

    @Test
    public void testRenderAscii_dimensionsAndCharacters() {
        // Encode a payload and render it; verify dimensions and characters
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length, "Rendered ASCII must have exactly 21 lines for a 21x21 matrix.");
        for (String line : lines) {
            assertEquals(21, line.length(), "Each line in rendered ASCII must have exactly 21 characters.");
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Rendered ASCII must only contain '#' for true and '.' for false.");
            }
        }
    }

    @Test
    public void testMatrixWithOneFlippedDataBit_corruptionRejection() {
        // Encode a payload and artificially modify the matrix; verify matrix validation fails and decoding throws an exception
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a known data bit in a known data cell
        for (int y = 0; y < Main.ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.SIZE; x++) {
                if (!isReservedOrQuietZoneCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    // Check that the matrix is no longer valid after corruption
                    assertFalse(Main.validate(matrix), "Matrix with corrupted data bit must not validate.");
                    // Check that the matrix cannot be decoded and throws an exception
                    Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertNotNull(exception.getMessage(), "Matrix with corrupted data bit must throw IllegalArgumentException during decode.");
                    // Restore the bit for potential further iteration in loop
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testMatrixWithOneAlteredFinderPatternCell_corruptionRejection() {
        // Encode a payload and artificially modify the matrix; verify matrix validation fails and decoding throws an exception
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Check each finder pattern's top-left cell and modify them; verify matrix validation fails and decoding throws an exception
        for (int y : new int[]{0, 0, 14}) {
            for (int x : new int[]{0, 14, 0}) {
                // Temporarily invert an important bit in a known data cell
                matrix[y][x] = !matrix[y][x];
                // Check that the matrix is no longer valid after corruption
                assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern must not validate.");
                // Check that the matrix cannot be decoded and throws an exception
                Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                assertNotNull(exception.getMessage(), "Matrix with corrupted finder pattern must throw IllegalArgumentException during decode.");
                // Restore the bit for potential further iteration in loop
                matrix[y][x] = !matrix[y][x];
            }
        }
    }

    private boolean isReservedOrQuietZoneCell(int y, int x) {
        // Check top-left 9x9 block (including quiet zones)
        if ((Math.abs(y - 4) <= 4 && Math.abs(x - 4) <= 4)) {
            return true;
        }
        // Check top-right 9x9 block (including quiet zones)
        if ((Math.abs(y - 4) <= 4 && Math.abs(x - 14 + 4) <= 4)) {
            return true;
        }
        // Check bottom-left 9x9 block (including quiet zones)
        if ((Math.abs(y - 14 + 4) <= 4 && Math.abs(x - 4) <= 4)) {
            return true;
        }
        return false;
    }
}