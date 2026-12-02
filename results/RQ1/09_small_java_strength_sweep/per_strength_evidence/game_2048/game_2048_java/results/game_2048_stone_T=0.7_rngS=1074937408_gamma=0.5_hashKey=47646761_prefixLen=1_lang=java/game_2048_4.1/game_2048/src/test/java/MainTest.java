import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // Test setup
        int[][] initialBoard = game.getBoard();
        int initialScore = game.getScore();

        // Test case
        assertEquals(0, initialScore, "Score should be 0 initially");

        int nonZeroTileCount = 0;
        for (int[] row : initialBoard) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Test setup
        int[][] initialBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);

        // Test case
        assertTrue(game.move(Main.Direction.LEFT), "Board should change after move LEFT");
        int expectedBoard[][] = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should be [4, 2, 0, 0] in the first row");
        assertEquals(4, game.getScore(), "Score should increase by 4");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Test setup
        int[][] initialBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, true);

        // Test case
        boolean result = game.move(Main.Direction.LEFT);
        int expectedBoard[][] = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertEquals(false, result, "move LEFT should be a no-op");
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should be unchanged");
        assertEquals(0, game.getScore(), "Score should be unchanged");
    }

    @Test
    public void testWinDetection() {
        // Test setup
        int[][] initialBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);

        // Test case
        assertTrue(game.isWon(), "isWon() should return true with a 2048 tile on the board");
    }
}