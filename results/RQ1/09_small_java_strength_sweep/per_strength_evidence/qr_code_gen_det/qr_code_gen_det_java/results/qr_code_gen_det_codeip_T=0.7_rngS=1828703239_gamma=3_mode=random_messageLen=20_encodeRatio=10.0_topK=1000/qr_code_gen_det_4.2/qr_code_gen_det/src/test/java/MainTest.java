// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // Smoke: call Main.main(String[] args) and ensure it returns without exceptions or IO side effects
    @Test
    void testMainSmokeRun() {
        // This test case is just a placeholder since Main.main doesn't produce any output or side effects.
        // It's more for ensuring the main method runs without throwing an exception.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    // Roundtrip: encodeToMatrix("HELLO" or similar), renderAscii for stability and dimensions, validate==true, detectPayload returns original text
    @Test
    void testEncodeDecodeRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Render to ASC-II for stability and dimension check
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals(22, asciiRendering.lines().count()); // 21 lines of matrix + 1 trailing empty line

        // Check if the matrix is valid
        assertTrue(Main.validate(matrix), "Matrix validation failed in roundtrip test.");

        // Decode the matrix to get the original payload
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload, "Roundtrip encoding and decoding did not return original payload.");
    }

    // Corruption (data cell): flip one non-reserved data bit; expect validate==false and detectPayload to throw IllegalArgumentException
    @Test
    void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCellsOrder = moduleMatrix.dataCellsOrder(moduleMatrix.MATRIX_SIZE);
        int randomDataCellIndex = new Random(0).nextInt(dataCellsOrder.size());
        int row = dataCellsOrder.get(randomDataCellIndex)[0];
        int col = dataCellsOrder.get(randomDataCellIndex)[1];
        matrix[row][col] = !matrix[row][col];

        // Check if the matrix is invalid after corruption
        assertFalse(Main.validate(matrix), "Matrix validation did not detect the corruption in roundtrip test.");

        // Attempt to decode the corrupted matrix to check if an exception is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    // Finder corruption: alter a finder pattern cell; expect validate==false and detectPayload to throw IllegalArgumentException
    @Test
    void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        // Top-left finder pattern at (0, 0), altering a non-core cell
        matrix[1][1] = !matrix[1][1];

        // Check if the matrix is invalid after corruption
        assertFalse(Main.validate(matrix), "Matrix validation did not detect the corruption in roundtrip test.");

        // Attempt to decode the corrupted matrix to check if an exception is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }
}