import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MainTest {

    @Test
    void testMain_SmokeRun_ReturnsNormally() {
        Main.main(new String[]{});
    }

    @Test
    void testRoundTrip_EncoderDecoder_Successful() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));
        String decodedPayload = Main.detectPayload(matrix);
        
        assertEquals(payload, decodedPayload);
    }

    @Test
    void testCorruption_Rejects_DataCellFlipped() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data cell that's not part of a Finder pattern
        matrix[2][2] = !matrix[2][2];
        
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    void testCorruption_Rejects_FinderPatternAltered() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter the center of one Finder pattern
        matrix[3][3] = !matrix[3][3];
        
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    void testValidate_ChecksumMismatch_Rejected() {
        String payload = "CHECKSUM";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Modify a payload byte to invalidate the checksum
        matrix[3][2] = !matrix[3][2];
        
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    void testValidate_LengthExceeds_PayloadSize_Rejected() {
        String payload = "TOOLONG"; // Length is larger than actual payload
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        
        byte lengthByte = (byte) 10; // Claiming length of 10 when payload only has 7
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        packet[0] = lengthByte;
        
        boolean[] bits = BitEncoder.toBitsMSB(packet);
        
        boolean[][] matrix = ModuleMatrix.newMatrix(ModuleMatrix.MATRIX_SIZE);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        
        ModuleMatrix.writeBits(matrix, bits);
        
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    void testRenderAscii_CorrectOutput_Stability() {
        String payload = "ASCII";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        String asciiOutput = Main.renderAscii(matrix);
        
        assertEquals(21, asciiOutput.split("\n").length); // 21 lines for 21x21 matrix
        assertEquals(21, asciiOutput.lines().mapToInt(String::length).distinct().sum()); // Each line must have 21 characters
    }
}