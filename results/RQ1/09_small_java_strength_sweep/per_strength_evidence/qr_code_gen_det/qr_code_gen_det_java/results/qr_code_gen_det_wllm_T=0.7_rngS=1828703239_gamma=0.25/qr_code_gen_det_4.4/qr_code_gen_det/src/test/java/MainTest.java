
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod_smokeRun() {
        // Call the main method and ensure it returns without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload_roundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload must match the original payload after encode and decode.");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Render ASCII must return a non-null string.");
        assertFalse(ascii.isEmpty(), "Render ASCII must return a non-empty string.");
        // Verify dimensions
        String[] rows = ascii.split("\n");
        assertEquals(Main.MATRIX_SIZE, rows.length, "Render ASCII must return the correct number of rows.");
        for (String row : rows) {
            assertEquals(Main.MATRIX_SIZE, row.length(), "Render ASCII must return the correct number of characters per row.");
            for (char c : row.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Render ASCII must contain only '#' or '.' characters.");
            }
        }

        // Validate matrix correctness
        assertTrue(Main.validate(matrix), "Matrix must be valid after encode and decode.");
    }

    @Test
    public void testMatrixWithOneFlippedBit_dataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one data bit in a known data cell
        for (int y : new int[]{11}) {
            for (int x : new int[]{11}) {
                // Make sure we do not flip a reserved cell
                if (((x < Main.FINDER_SIZE + Main.QUIET_ZONE && y < Main.FINDER_SIZE + Main.QUIET_ZONE)) ||
                        ((x < Main.FINDER_SIZE + Main.QUIET_ZONE && y > Main.MATRIX_SIZE - (Main.FINDER_SIZE + Main.QUIET_ZONE)) ||
                                (x > Main.MATRIX_SIZE - (Main.FINDER_SIZE + Main.QUIET_ZONE) && y < Main.FINDER_SIZE + Main.QUIET_ZONE)))) {
                    continue;
                }
                matrix[y][x] = !matrix[y][x];

                // Check that the matrix is no longer considered valid
                assertFalse(Main.validate(matrix), "Matrix with one data bit flipped must be marked as invalid.");

                // Check that the detector throws an exception when presented with corrupted matrix
                Exception exception = assertThrows(
                        IllegalArgumentException.class,
                        () -> Main.detectPayload(matrix),
                        "Matrix with one data bit flipped must throw IllegalArgumentException during decode."
                );
                assertNotNull(exception.getMessage(), "Exception must have a message associated with it.");
            }
        }
    }

    @Test
    public void testMatrixWithOneAlteredFinder_finderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter one finder pattern in a known data cell
        for (int y : new int[]{1}) {
            for (int x : new int[]{1}) {
                // Make sure we do not alter reserved quiet zones or other critical areas
                if (((x < Main.FINDER_SIZE + Main.QUIET_ZONE - 1 && y < Main.FINDER_SIZE + Main.QUIET_ZONE - 1)) ||
                        ((x < Main.FINDER_SIZE + Main.QUIET_ZONE - 1 && y > Main.MATRIX_SIZE - (Main.FINDER_SIZE + Main.QUIET_ZONE - 1)) ||
                                (x > Main.MATRIX_SIZE - (Main.FINDER_SIZE + Main.QUIET_ZONE - 1) && y < Main.FINDER_SIZE + Main.QUIET_ZONE - 1)))) {
                    continue;
                }

                // Flip a known black pixel to white
                matrix[y][x] = !matrix[y][x];

                // Check that the matrix is no longer considered valid
                assertFalse(Main.validate(matrix), "Matrix with one finder bit altered must be marked as invalid.");

                // Check that the detector throws an exception when presented with corrupted matrix
                Exception exception = assertThrows(
                        IllegalArgumentException.class,
                        () -> Main.detectPayload(matrix),
                        "Matrix with one finder bit altered must throw IllegalArgumentException during decode."
                );
                assertNotNull(exception.getMessage(), "Exception must have a message associated with it.");
            }
        }
    }
}