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
        assertEquals(21, asciiOutput.split("\n").length);

        assertTrue(Main.validate(matrix));
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
    }

    @Test
    void testDataOverflow() {
        String payload = "ThisPayloadIsWayTooLargeToFitIntoTheFixedMatrixCapacityWithoutErroring";
        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.encodeToMatrix(payload)
        );
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Payload overflow capacity."));
    }

    @Test
    void testCorruptDataBit() {
        String payload = "TESTPAYLOAD";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        matrix[2][2] = !matrix[2][2];  // Corrupt a data bit

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.detectPayload(matrix)
        );
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Invalid QR code matrix."));
    }

    @Test
    void testCorruptFinderPattern() {
        String payload = "TESTPAYLOAD";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        matrix[2][2] = !matrix[2][2];  // Corrupt a part of finder pattern
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.detectPayload(matrix)
        );
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Invalid QR code matrix."));
    }
}