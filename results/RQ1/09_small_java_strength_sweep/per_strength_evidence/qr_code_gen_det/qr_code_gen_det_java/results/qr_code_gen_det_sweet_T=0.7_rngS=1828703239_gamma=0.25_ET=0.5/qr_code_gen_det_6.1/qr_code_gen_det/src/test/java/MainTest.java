
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod() {
        // Call the main method and ensure it returns without exceptions
        Main.main(new String[]{"test"});
        // No assertions needed since main is expected to be side-effect-free
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        // Encode a payload and immediately decode it back to ensure correctness
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        String recoveredPayload = Main.detectPayload(matrix);
        assertEquals(originalPayload, recoveredPayload, "Original and recovered payloads should match");
    }

    @Test
    public void testMatrixValidity() {
        // Encode a payload and validate the matrix to ensure validity
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding a payload");
    }

    @Test
    public void testMatrixRendering() {
        // Encode a payload and render it to ASCII
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII representation should not be null");
        assertFalse(ascii.isEmpty(), "Rendered ASCII representation should not be empty");
        // Check the number of lines in the ASCII representation
        String[] lines = ascii.split("\n");
        assertEquals(ModuleMatrix.MATRIX_SIZE, lines.length, "Rendered ASCII should have exactly 21 lines");
        for (String line : lines) {
            assertEquals(ModuleMatrix.MATRIX_SIZE, line.length(), "Each line in ASCII representation should have exactly 21 characters");
        }
    }

    @Test
    public void testDataMatrixWithBitFlippedShouldInvalidateTheMatrix() {
        // Encode a payload and modify the matrix to introduce corruption, then assert invalidity
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Flip one data bit in the matrix to introduce corruption
        // Choose a random valid data cell, which is guaranteed to be within the matrix and not part of the finders and quiet zones
        for (int y = 0; y < ModuleMatrix.MATRIX_SIZE; y++) {
            for (int x = 0; x < ModuleMatrix.MATRIX_SIZE; x++) {
                if (!isReservedOrQuieterPatternCell(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    // Check that the matrix is now invalid
                    assertFalse(Main.validate(matrix), "Matrix with corrupted bits should be invalid");
                    // Check that payload detection throws an exception oninvalid matrix
                    Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertNotNull(exception.getMessage(), "Exception for detecting on invalid matrix should have a message");
                    // Restore the bit to its original state before continuing search or ending test
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testMatrixWithFinderAlteredShouldInvalidateTheMatrix() {
        // Encode a payload and modify the matrix to introduce corruption, then assert invalidity
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Choose a known fixed cell positions in a FinderPattern template and modify them to introduce corruption
        // Top-left FinderPattern (cell known safe modification 4,2, which is outside the center quiet zones)
        modifyCellValue(matrix, 4, 2, (value) -> !value);
        assertFalse(Main.validate(matrix), "Matrix with corrupted top-left FinderPattern should be invalid");
        // Check that payload detection throws an exception on invalid matrix
        Exception exceptionTL = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exceptionTL.getMessage(), "Exception for detecting on invalid matrix should have a message");

        // Restore value in order to check the Top Right finder pattern next
        modifyCellValue(matrix, 4, 2, (value) -> !value);

        // Top-right FinderPattern (cell known safe modification 4,24, which is outside the center quiet zones)
        modifyCellValue(matrix, 4, 15);
        assertFalse(Main.validate(matrix), "Matrix with corrupted top-right FinderPattern should be invalid");
        // Check that payload detection throws an exception on invalid matrix
        Exception exceptionTR = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exceptionTR.getMessage(), "Exception for detecting on invalid matrix should have a message");

        // Restore value in order to check the Top Right finder pattern next
        modifyCellValue(matrix, 4, 15);

        // Bottom-left FinderPattern (cell known safe modification 24,2, which is outside the center quiet zones)
        modifyCellValue(matrix, 15, 2);
        assertFalse(Main.validate(matrix), "Matrix with corrupted bottom-left FinderPattern should be invalid");
        // Check that payload detection throws an exception on invalid matrix
        Exception exceptionBL = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exceptionBL.getMessage(), "Exception for detecting on invalid matrix should have a message");
    }

    private boolean isReservedOrQuieterPatternCell(int x, int y) {
        // Check top-left 9x9 block, bottom-left 9x9 block, top-right 9x9 block, quiet zones
        return ((((y < 9) || (y >= ModuleMatrix.MATRIX_SIZE - 9 )) && ((x < 9) || (x >= ModuleMatrix.MATRIX_SIZE - 9 ))));
    }

    private void modifyCellValue(boolean[][] matrix, int x, int y) {
        // Simple toggle operation as a modification for default behavior
        modifyCellValue(matrix, x, y, (value) -> !value);
    }

    private void modifyCellValue(boolean[][] matrix, int x, int y, java.util.function.Function<Boolean, Boolean> modifier) {
        // Use function modifier provided or a predefined toggle operation on specified cell
        // This function allows specifying more complex modifications, including restoration using the identity function or others
        // Note: This function ensures bounds are not overrun as long as caller adheres to defined boundaries.
        //       No checks included to simplify example and assume caller already verified the point within data cells or other valid regions.
        matrix[y][x] = modifier.apply(matrix[y][x]);
    }
}