import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main.main asserts correctness internally, we don't need to capture any output
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);
        
        // Validate the matrix before detecting the payload
        assertTrue(Main.validate(matrix));
        
        // Detect the payload and compare with the original
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixturePayload, detectedPayload);
        
        // Render the ASCII representation for stability check
        String asciiRepresentation = Main.renderAscii(matrix);
        assertNotNull(asciiRepresentation);
        assertEquals(21, asciiRepresentation.split("\n").length);
    }

    @Test
    public void testCorruptedDataBit() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Flip a data bit (not part of reserved cells)
        boolean flipped = false;
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!ModuleMatrix.isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    flipped = true;
                    break;
                }
            }
            if (flipped) {
                break;
            }
        }

        // Validate the matrix should now fail
        assertFalse(Main.validate(matrix));

        // Detecting payload should now throw an exception
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testCorruptedFinderPattern() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Alter a finder pattern bit
        matrix[0][0] = !matrix[0][0];

        // Validate the matrix should now fail
        assertFalse(Main.validate(matrix));

        // Detecting payload should now throw an exception
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}