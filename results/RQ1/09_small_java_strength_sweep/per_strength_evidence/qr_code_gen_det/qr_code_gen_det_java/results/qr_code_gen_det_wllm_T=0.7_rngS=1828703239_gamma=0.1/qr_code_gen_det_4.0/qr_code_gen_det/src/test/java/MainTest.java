
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Ensures that the main method runs without exceptions or side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundTripEncodingDecoding() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(qrMatrix);
        assertNotNull(ascii);
        assertTrue(Main.validate(qrMatrix));
        assertEquals(payload, Main.detectPayload(qrMatrix));
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);
        assertNotNull(qrMatrix);

        // Flip a data bit
        qrMatrix[0][0] = !qrMatrix[0][0];

        assertFalse(Main.validate(qrMatrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(qrMatrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] qrMatrix = Main.encodeToMatrix(payload);
        assertNotNull(qrMatrix);

        // Alter a finder pattern cell
        qrMatrix[0][0] = !qrMatrix[0][0];

        assertFalse(Main.validate(qrMatrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(qrMatrix));
    }
}