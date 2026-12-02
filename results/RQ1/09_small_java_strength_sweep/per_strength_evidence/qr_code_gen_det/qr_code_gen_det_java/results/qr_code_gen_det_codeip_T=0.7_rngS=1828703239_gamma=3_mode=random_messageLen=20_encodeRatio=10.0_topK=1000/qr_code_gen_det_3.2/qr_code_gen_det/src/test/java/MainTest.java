import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class MainTest {

    @Test
    void smokeTest() {
        // This test checks that Main.main completes normally without exceptions.
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            Assertions.fail("Main.main should not throw exceptions during normal execution.", e);
        }
    }

    @Test
    void roundTripTest() {
        // This test checks a round-trip encoding and detection of a payload.
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        Assertions.assertTrue(Main.validate(matrix), "Matrix validation should pass after encoding.");
        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(originalPayload, detectedPayload, "Detected payload should match original payload.");
    }

    @Test
    void dataBitCorruptionTest() {
        // This test checks that matrix validation and detection fail after corrupting a data bit.
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Corrupt a data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix(21);
        moduleMatrix.reserveFinderZones();
        moduleMatrix.placeFinderPatterns();
        moduleMatrix.writeBits(new BitEncoder().toBitsMSB(new BitEncoder().buildPacket(new BitEncoder().utf8Bytes(originalPayload))));
        
        // Flip the bit at a non-reserved cell
        for (int i = 0; i < moduleMatrix.dataCellsOrder().size(); i++) {
            int[] cell = moduleMatrix.dataCellsOrder().get(i);
            if (!moduleMatrix.reserveFinderZones()) {
                matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];
                break;
            }
        }

        Assertions.assertFalse(Main.validate(matrix), "Matrix validation should fail after corrupting a data bit.");
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Detection should throw IllegalArgumentException after corrupting a data bit.");
    }

    @Test
    void finderPatternCorruptionTest() {
        // This test checks that matrix validation and detection fail after corrupting a finder pattern.
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Corrupt the top-left finder pattern
        for (int i = 0; i < FinderPattern.PATTERN_SIZE; i++) {
            for (int j = 0; j < FinderPattern.PATTERN_SIZE; j++) {
                matrix[i][j] = !matrix[i][j];
                break; // Corrupt just one bit
            }
        }

        Assertions.assertFalse(Main.validate(matrix), "Matrix validation should fail after corrupting the top-left finder pattern.");
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        }, "Detection should throw IllegalArgumentException after corrupting the top-left finder pattern.");
    }
}