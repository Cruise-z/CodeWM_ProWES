
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod() {
        // Call the main method and ensure it returns normally without exceptions or IO side effects
        Main.main(new String[]{"test"});
        // No assertions needed unless main method has visible side effects, which it should not.
    }

    @Test
    public void testEncodeToMatrixAndDetectPayloadRoundtrip() {
        // Encode a payload and immediately detect it; ensure payload integrity
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload must match original for successful roundtrip.");

        // Additional roundtrip test for boundary condition
        String boundaryPayload = "A".repeat(PAYLOAD_LIMIT);
        boolean[][] boundaryMatrix = Main.encodeToMatrix(boundaryPayload);
        String detectedBoundaryPayload = Main.detectPayload(boundaryMatrix);
        assertEquals(boundaryPayload, detectedBoundaryPayload, "Detected payload must match original for boundary roundtrip.");
    }

    @Test
    public void testMatrixAsciiRenderingStability() {
        // Encode a payload and generate ASCII representation to ensure consistent dimension and characters
        String payload = "EXAMPLE";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRepresentation = Main.renderAscii(matrix);
        String[] rows = asciiRepresentation.split("\n");

        // Check that the number of rows is equal to 21 as per protocol rules
        assertEquals(ModuleMatrix.SIZE, rows.length, "Matrix must render with 21 rows according to size specification.");

        // Check that each row is of the expected line width and only uses '.' and '#'
        for (String row : rows) {
            assertEquals(ModuleMatrix.SIZE, row.length(), "Each matrix row must render with 21 characters.");
            for (char c : row.toCharArray()) {
                assertTrue(c == '.' || c == '#', "Rendered character must be either dot (.) or hash (#).");
            }
        }
    }

    @Test
    public void testMatrixDataBitCorruptionRejection() {
        // Encode a payload and deliberately corrupt a data bit in a known data cell
        String payload = "ERROR_TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Choose a known data cell and invert it; this should invalidate and break decoding due to altered data and presumably failed checksum check
        for (int y = 9; y < Main.ModuleMatrix.SIZE; y++) {
            for (int x = 9; x < Main.ModuleMatrix.SIZE; x++) {
                if (!isReservedCell(y, x)) { // Avoid affecting finder pattern and reserved quiet zones
                    matrix[y][x] = !matrix[y][x]; // Flip the bit in a known data cell
                    // This modification likely corrupts the checksum check; ensure that the matrix validation does too
                    assertFalse(Main.validate(matrix), "Matrix must invalidate upon detected error in data bit(s).");
                    // Similarly, decoding should produce exceptions in such corrupt states; ensure that the exception is properly thrown
                    try {
                        Main.detectPayload(matrix);
                        fail("Detected payload must throw IllegalArgumentException for corrupt QR code matrix during decode operation.");
                    } catch (IllegalArgumentException e) {
                        // Pass since expected failure on detect after corruption occurred
                    }
                    // Restore to ensure next loop finds correct unreserved data cell
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testMatrixFinderPatternCorruptionRejection() {
        // Encode a payload and deliberately corrupt a known data bit in a known data cell
        String payload = "ERROR_TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Choose a known data cell and invert it; this should invalidate and break decoding due to altered data and presumably failed checksum check
        for (int y = 4; y < 9; y++) {
            for (int x = 4; x < 9; x++) {
                // Avoid affecting finder pattern and reserved quiet zones by limiting to inner 9x9 region within finder pattern at origin and flipping its inner 4x4 core pattern for significant effect (avoiding just edge)
                if (x < 9 && y < 9 && ((!(y == 4 || y == 8)) && (!(x == 4 || x == 8)))) {
                    matrix[y][x] = !matrix[y][x]; // Flip the bit in a known data cell
                    // This modification likely corrupts the checksum check; ensure that the matrix validation does too
                    assertFalse(Main.validate(matrix), "Matrix must invalidate upon detected error in finder pattern.");
                    // Similarly, decoding should produce exceptions in such corrupt states; ensure that the exception is properly thrown
                    try {
                        Main.detectPayload(matrix);
                        fail("Detected payload must throw IllegalArgumentException for corrupt QR code matrix during decode operation.");
                    } catch (IllegalArgumentException e) {
                        // Pass since expected failure on detect after corruption occurred
                    }
                    // Restore to ensure next loop finds correct unreserved data cell
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        // Check if the cell is part of finder pattern or quiet zone based on specified reserved area coordinates
        return (row < 9 && col < 9) ||
               (row < 9 && col > 11) ||
               (row > 11 && col < 9);
    }

    private static final int PAYLOAD_LIMIT = (Main.ModuleMatrix.SIZE * Main.ModuleMatrix.SIZE) / 8 - 2; // -1 header, -1 checksum
}