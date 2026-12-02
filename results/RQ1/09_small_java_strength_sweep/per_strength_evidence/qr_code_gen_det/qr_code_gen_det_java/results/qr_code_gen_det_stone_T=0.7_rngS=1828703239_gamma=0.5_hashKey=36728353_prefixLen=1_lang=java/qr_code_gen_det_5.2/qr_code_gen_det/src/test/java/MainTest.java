import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.lang.IllegalArgumentException;

public class MainTest {

    @Test
    public void testMainFunction() {
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main function should run without throwing an exception");
        }
    }

    @Test
    public void testEncodeToMatrixValidPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testEncodeToMatrixInvalidLongPayload() {
        String longPayload = new String(new char[256]).replace("\0", "X");
        assertThrows(IllegalArgumentException.class, () -> Main.encodeToMatrix(longPayload));
    }

    @Test
    public void testRenderAsciiStabilityAndCorrectness() {
        String expectedAscii = 
            ".#####...#.#####...#.#####........." + '\n' +
            ".#...#.##.#...#.##.#...#.##.....#" + '\n' +
            ".#...#.##.#...#.##.#...#.##.....#" + '\n' +
            ".#####...#.#####...#.#####......#" + '\n' +
            "...#.......#.......#.......#...." + '\n' +
            "...#.......#.......#.......#...." + '\n' +
            "...#.......#.......#.......#...." + '\n' +
            ".#####...#.#####...#.#####......#" + '\n' +
            ".#...#.##.#...#.##.#...#.##.....#" + '\n' +
            ".#...#.##.#...#.##.#...#.##.....#" + '\n' +
            ".#####...#.#####...#.#####......#" + '\n' +
            "...#.......#.......#.......#...." + '\n' +
            "...#.......#.......#.......#...." + '\n' +
            "...#.......#.......#.......#...." + '\n' +
            ".#####...#.#####...#.#####......#" + '\n' +
            ".#...#.##.#...#.##.#...#.##.....#" + '\n' +
            ".#...#.##.#...#.##.#...#.##.....#" + '\n' +
            ".#####...#.#####...#.#####......#" + '\n' +
            "...#.......#.......#.......#...." + '\n' +
            "...#.......#.......#.......#...." + '\n' +
            "...#.......#.......#.......#...." + '\n';
        String actualAscii = Main.renderAscii(Main.encodeToMatrix("HELLO"));
        assertEquals(expectedAscii, actualAscii);
    }

    @Test
    public void testDataBitCorruption() {
        String payload = "HELLO";
        boolean[][] validMatrix = Main.encodeToMatrix(payload);
        
        boolean[][] corruptedMatrix = new boolean[validMatrix.length][];
        for (int row = 0; row < validMatrix.length; ++row) {
            corruptedMatrix[row] = validMatrix[row].clone();
        }
        
        int flippedRow = 5;
        int flippedCol = 5;
        if (corruptedMatrix[flippedRow][flippedCol]) {
            corruptedMatrix[flippedRow][flippedCol] = false;
        } else {
            corruptedMatrix[flippedRow][flippedCol] = true;
        }
            
        assertFalse(Main.validate(corruptedMatrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(corruptedMatrix));
    }

    @Test
    public void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] validMatrix = Main.encodeToMatrix(payload);
        
        boolean[][] corruptedMatrix = new boolean[validMatrix.length][];
        for (int row = 0; row < validMatrix.length; ++row) {
            corruptedMatrix[row] = validMatrix[row].clone();
        }
        
        // Flip one of the corner finder cells
        int flippedRow = 3;
        int flippedCol = 3;
        if (corruptedMatrix[flippedRow][flippedCol]) {
            corruptedMatrix[flippedRow][flippedCol] = false;
        } else {
            corruptedMatrix[flippedRow][flippedCol] = true;
        }
            
        assertFalse(Main.validate(corruptedMatrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(corruptedMatrix));
    }
}