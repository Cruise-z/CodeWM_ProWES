import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDecodeRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String rendered = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix), "Matrix should be valid after encoding");
        assertEquals(payload, Main.detectPayload(matrix), "Decoded payload should match original");
        assertEquals(21, rendered.split("\n").length, "Rendered matrix should have 21 lines");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a data cell
        matrix[1][1] = !matrix[1][1];
        assertFalse(Main.validate(matrix), "Matrix should be invalid after data cell corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage(), "Decoding should fail with invalid matrix");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell
        matrix[3][3] = !matrix[3][3];
        assertFalse(Main.validate(matrix), "Matrix should be invalid after finder pattern corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertEquals("Invalid matrix", exception.getMessage(), "Decoding should fail with invalid matrix");
    }
}