import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class MainTest {
    @Test
    public void testMain() {
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
    }

    @Test
    public void testCorruptionRejectionDataBit() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        matrix[2][2] = !matrix[2][2]; // Corrupt a data bit outside the reserved area
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testCorruptionRejectionFinder() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        matrix[2][2] = !matrix[2][2]; // Corrupt a corner of the top-left finder pattern
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testValidateMatrixDimensions() {
        boolean[][] matrix = new boolean[21][21];
        assertTrue(Main.validate(matrix));

        boolean[][] tooSmallMatrix = new boolean[20][21];
        assertFalse(Main.validate(tooSmallMatrix));

        boolean[][] tooTallMatrix = new boolean[22][21];
        assertFalse(Main.validate(tooTallMatrix));

        boolean[][] tooNarrowMatrix = new boolean[21][20];
        assertFalse(Main.validate(tooNarrowMatrix));

        boolean[][] tooWideMatrix = new boolean[21][22];
        assertFalse(Main.validate(tooWideMatrix));
    }

    @Test
    public void testValidateFinderPatterns() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        matrix[3][2] = !matrix[3][2]; // Corrupt a cell within the top-left finder pattern
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        matrix = Main.encodeToMatrix(payload);
        matrix[3][17] = !matrix[3][17]; // Corrupt a cell within the top-right finder pattern
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        matrix = Main.encodeToMatrix(payload);
        matrix[17][2] = !matrix[17][2]; // Corrupt a cell within the bottom-left finder pattern
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testValidateQuietZones() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        matrix[2][2] = true; // Corrupt a cell within the quiet zone around the top-left finder pattern
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        matrix = Main.encodeToMatrix(payload);
        matrix[2][17] = true; // Corrupt a cell within the quiet zone around the top-right finder pattern
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

        matrix = Main.encodeToMatrix(payload);
        matrix[17][2] = true; // Corrupt a cell within the quiet zone around the bottom-left finder pattern
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testRenderAscii() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiOutput = Main.renderAscii(matrix);
        assertNotNull(asciiOutput);
        assertEquals(21, asciiOutput.split("\n").length); // Each line represents a row in the 21x21 matrix
    }

    @Test
    public void testPayloadOverflow() {
        String payload = "ThisPayloadIsTooLongToBeEncodedWithinTheAvailableDataCapacityOfThisFixedMatrixSizeAndShouldThrowAnExceptionOnEncoding";
        assertThrows(IllegalArgumentException.class, () -> Main.encodeToMatrix(payload));
    }
}