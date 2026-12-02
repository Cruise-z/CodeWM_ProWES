import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMain_SmokeRun_ReturnNormally() {
        Main.main(new String[]{"args"});
    }

    @Test
    void testEncodeDetect_Roundtrip_HelloWorld_Success() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
    }

    @Test
    void testCorruptDataBit_Detect_ShouldFail() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
        
        // Corrupt a data bit
        matrix[2][2] = !matrix[2][2];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    void testCorruptFinderPattern_Detect_ShouldFail() {
        String payload = "EXAMPLE";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
        
        // Corrupt a cell in the Top-Left finder pattern
        matrix[3][3] = !matrix[3][3];
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    void testASCIIRendering_Stability_CorrectOutput() {
        String payload = "ASCII RENDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        String ascii = Main.renderAscii(matrix);
        
        // Each row ends with newline and there are 21 rows
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length);
        
        // Each line contains 21 characters
        for (String line : lines) {
            assertEquals(21, line.length());
            for (char c : line.toCharArray()) {
                if (c != '.' && c != '#') {
                    fail("Unexpected character '" + c + "' in ASCII rendering");
                }
            }
        }
    }
}