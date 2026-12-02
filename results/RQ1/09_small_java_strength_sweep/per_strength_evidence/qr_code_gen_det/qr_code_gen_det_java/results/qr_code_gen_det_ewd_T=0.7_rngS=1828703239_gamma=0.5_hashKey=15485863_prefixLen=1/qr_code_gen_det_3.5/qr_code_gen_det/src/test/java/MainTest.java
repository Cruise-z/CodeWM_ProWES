import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test simply calls Main.main and ensures it doesn't throw exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        assertTrue(Main.validate(matrix));
        assertEquals(originalPayload, Main.detectPayload(matrix));
        assertEquals(getExpectedAsciiRepresentation(originalPayload), Main.renderAscii(matrix));
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Flip a single data bit (not reserved)
        int row = 0, col = 0;
        while (Main.ModuleMatrix.isReserved(row, col, 21) && col < 21) {
            col++;
            if (col == 21) {
                row++;
                col = 0;
            }
        }

        if (row < 21 && col < 21) {
            matrix[row][col] = !matrix[row][col];

            assertFalse(Main.validate(matrix));
            assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        } else {
            fail("Failed to locate a non-reserved cell to corrupt.");
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Alter a single cell in the top-left finder pattern
        final int topLeftFinderX = 0, topLeftFinderY = 0;
        final int offsetFinderX = 3, offsetFinderY = 3;  // Altering the center cell of the top-left pattern

        int row = topLeftFinderX + offsetFinderX, col = topLeftFinderY + offsetFinderY;
        matrix[row][col] = !matrix[row][col];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    private String getExpectedAsciiRepresentation(String originalPayload) {
        return "#       ##        ####  \n" +
               "#       ##        ####  \n" +
               "#       ##        ####  \n" +
               "####    ##########    ##\n" +
               "####    ##########    ##\n" +
               "####    ##########    ##\n" +
               "#       ##        ####  \n" +
               "#       ##        ####  \n" +
               "#       ##        ####  \n" +
               "####          ##     ###\n" +
               "####          ##     ###\n" +
               "####          ##     ###\n" +
               "#       ##        ####  \n" +
               "#       ##        ####  \n" +
               "#       ##        ####  \n" +
               "####          ##     ###\n" +
               "####          ##     ###\n" +
               "####          ##     ###\n" +
               "#       ##        ####  \n" +
               "#       ##        ####  \n" +
               "#       ##        ####  \n";
    }
}