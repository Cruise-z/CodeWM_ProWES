import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMainFunctionality() {
        Main.main(new String[]{"unused argument"});
    }

    @Test
    void testEndToEndEncodingAndDetection() {
        String payload = "TESTPAYLOAD";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        String asciiOutput = Main.renderAscii(matrix);
        assertNotNull(asciiOutput);
        assertEquals(21 * 22, asciiOutput.length()); // 21 lines of 21 characters each plus new lines

        assertTrue(Main.validate(matrix));
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
    }

    @Test
    void testDataBitOverflow() {
        String payload = "THISPAYLOADWILLNOTFITINTOTWENTYTONECELLSANDCAUSETHEBITSOVERFLOWEXCEPTIONTOTRIGGERTHUSWEINCLUDEALARGEAMOUNTOFCHARSHERE";
        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.encodeToMatrix(payload),
            "Expected encodeToMatrix payload to throw, but it didn't."
        );
        assertEquals("Payload overflow capacity.", exception.getMessage());
    }

    @Test
    void testDataBitFlipCorruption() {
        String payload = "TESTCORRUPTION";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Intentionally flip a data bit to simulate a corruption
        matrix[3][5] = !matrix[3][5];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.detectPayload(matrix),
            "Expected detectPayload on corrupted matrix to throw, but it didn't."
        );
        assertEquals("Invalid QR code matrix.", exception.getMessage());
    }

    @Test
    void testFinderPatternCorruption() {
        String payload = "TESTCORRUPTION";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Intentionally corrupt a corner of one of the finders
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.detectPayload(matrix),
            "Expected detectPayload on corrupted matrix to throw, but it didn't."
        );
        assertEquals("Invalid QR code matrix.", exception.getMessage());
    }
}