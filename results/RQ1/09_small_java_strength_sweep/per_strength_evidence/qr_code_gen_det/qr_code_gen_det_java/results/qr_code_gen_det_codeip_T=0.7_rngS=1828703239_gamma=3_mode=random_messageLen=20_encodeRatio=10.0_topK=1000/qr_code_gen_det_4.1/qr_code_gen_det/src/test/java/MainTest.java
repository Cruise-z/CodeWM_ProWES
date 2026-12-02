// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // Smoke test to ensure Main.main completes without exceptions.
    @Test
    void testMainSmokeRun() {
        // Calling Main.main should execute without throwing any exceptions.
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    // Round-trip encode and decode test to verify data integrity.
    @Test
    void testRoundtripEncodeDecode() {
        // Define the test payload.
        String payload = "HELLO";
        
        // Encode the payload into a matrix.
        boolean[][] encodedMatrix = Main.encodeToMatrix(payload);

        // Render the matrix to verify dimensions and content format.
        String asciiRendering = Main.renderAscii(encodedMatrix);

        // Ensure ASCII rendering dimensions match a 21x21 grid.
        assertEquals(22, asciiRendering.lines().count()); // 21 rows plus a line for the last newline

        // Verify that the matrix is valid.
        assertTrue(Main.validate(encodedMatrix));

        // Decode the matrix back to the original payload.
        String decodedPayload = Main.detectPayload(encodedMatrix);

        // Ensure that the decoded payload matches the original payload.
        assertEquals(payload, decodedPayload);
    }

    // Corruption test to verify detection of a flipped bit in a non-reserved cell.
    @Test
    void testDataBitFlipRejection() {
        // Define the test payload and create the matrix.
        String payload = "HELLO";
        boolean[][] encodedMatrix = Main.encodeToMatrix(payload);

        // Flip a bit that is not in any reserved cells (finder pattern or quiet zone).
        // Choose a safe cell that will definitely not be in any reserved zones:
        // Data cells are written row-major from the start of each row.
        // Finder patterns are in the top-left (0,0), top-right (0,14), and bottom-left (14,0) corners.
        // Let's flip a bit near the middle to avoid finder patterns and quiet zones.
        // Assuming we know the layout, we will manually choose a cell outside reserved zones:
        // This is a safe assumption because our data placement avoids reserved cells.
        flipBit(encodedMatrix, 8, 8); // Example position that does not intersect with finder patterns

        // Verify that validation rejects the corrupted matrix.
        assertFalse(Main.validate(encodedMatrix));

        // Verify that decoding throws an IllegalArgumentException due to the corruption.
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(encodedMatrix);
        });
    }

    // Finder corruption test to verify detection of altered finder patterns.
    @Test
    void testFinderPatternCorruptionRejection() {
        // Define the test payload and create the matrix.
        String payload = "HELLO";
        boolean[][] encodedMatrix = Main.encodeToMatrix(payload);

        // Corrupt a cell in one of the finder patterns.
        // Let's change the cell in the middle of the top-left finder pattern.
        // Finder patterns are centered around (0,0), (0,14), and (14,0) with quiet zones around them.
        // Modify a cell within one of those patterns.
        corruptFinderPattern(encodedMatrix, 0, 0, 3, 3);

        // Verify that validation rejects the corrupted matrix.
        assertFalse(Main.validate(encodedMatrix));

        // Verify that decoding throws an IllegalArgumentException due to the corruption.
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(encodedMatrix);
        });
    }

    // Helper function to flip a bit in a given matrix cell.
    private void flipBit(boolean[][] matrix, int row, int col) {
        // Ensure the row and column are within valid bounds.
        assertTrue(row >= 0 && row < Main.MATRIX_SIZE, "Row index out of bounds");
        assertTrue(col >= 0 && col < Main.MATRIX_SIZE, "Column index out of bounds");

        // Flip the bit.
        matrix[row][col] = !matrix[row][col];
    }

    // Helper function to corrupt a cell within a specific finder pattern in the matrix.
    private void corruptFinderPattern(boolean[][] matrix, int finderTopLeftX, int finderTopLeftY, int relativeX, int relativeY) {
        // Calculate the absolute position in the matrix.
        int row = finderTopLeftX + relativeX;
        int col = finderTopLeftY + relativeY;

        // Ensure the row and column are within valid bounds and the cell is part of a finder pattern.
        assertTrue(row >= finderTopLeftX && row <= finderTopLeftX + 7, "Row index out of bounds of Finder Pattern");
        assertTrue(col >= finderTopLeftY && col <= finderTopLeftY + 7, "Column index out of bounds of Finder Pattern");

        // Flip the bit within the pattern cell.
        flipBit(matrix, row, col);
    }
}