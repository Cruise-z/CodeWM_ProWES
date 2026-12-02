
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
        // Main.main does not leave any state for testing, so we focus on Game initialization
        int[][] board = game.getBoard();
        int emptyCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell == 0) {
                    emptyCount++;
                }
            }
        }
        assertEquals(14, emptyCount, "There should be exactly 14 zeros in the initial board.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a board where a single move left results in a merge and score accumulation
        game.setBoardFixture(new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        assertTrue(game.move(Main.Direction.LEFT), "Move left should return true since the board changed.");
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match expected after merging.");
        assertEquals(4, game.getScore(), "Score should increase by 4 due to the merge.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a board where a move left does nothing
        game.setBoardFixture(new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, true);

        assertFalse(game.move(Main.Direction.LEFT), "Move left should return false since the board did not change.");
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should remain unchanged on non-op move.");
        assertEquals(0, game.getScore(), "Score should remain zero on non-op move.");
    }

    @Test
    public void testWinDetection() {
        // Setup a board where a win condition is met with a 2048 tile
        game.setBoardFixture(new int[][]{
            {1024, 0, 0, 0},
            {512, 0, 0, 0},
            {512, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        assertTrue(game.move(Main.Direction.RIGHT), "Move right should result in a win condition.");
        assertTrue(game.isWon(), "isWon() should return true since there is a 2048 tile.");
    }
}