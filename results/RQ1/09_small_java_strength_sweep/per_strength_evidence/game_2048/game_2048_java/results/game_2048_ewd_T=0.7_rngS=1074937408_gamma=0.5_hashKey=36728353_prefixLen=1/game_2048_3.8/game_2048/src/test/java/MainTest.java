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
        int[][] board = game.getBoard();
        int score = game.getScore();

        int nonZeroTilesCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) nonZeroTilesCount++;
            }
        }

        assertTrue(nonZeroTilesCount == 2, "Initial state must have exactly two non-zero tiles");
        assertEquals(0, score, "Initial score must be 0");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] board = new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(board, false);

        game.move(Main.Direction.LEFT);

        int[][] afterMove = game.getBoard();
        int score = game.getScore();

        assertTrue(Arrays.equals(afterMove[0], new int[]{4, 2, 0, 0}), "Move LEFT must merge correctly and not allow double merge");
        assertEquals(4, score, "Move LEFT must increase score by 4");
        assertTrue(game.getScore() == 4, "Final score should be 4");
        assertTrue(game.getBoard()[0][1] == 2, "Should leave one unmerged 2");
        assertTrue(game.getBoard()[0][3] == 0, "Should leave the last column as empty");

    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] board = new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(board, true);

        boolean moved = game.move(Main.Direction.LEFT);

        int[][] afterMove = game.getBoard();
        int score = game.getScore();

        assertFalse(moved, "Move LEFT must not change board when it's already sorted in one direction");
        assertTrue(Arrays.equals(afterMove[0], new int[]{2, 0, 0, 0}), "Move LEFT must not change board when it's already sorted in one direction");
        assertTrue(game.getScore() == 0, "Final score should remain 0");
        assertTrue(game.getBoard()[0][1] == 0, "Should leave the second column as empty");
        assertTrue(game.getBoard()[0][3] == 0, "Should leave the last column as empty");

    }

    @Test
    public void testWinDetection() {
        int[][] board = new int[][]{
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(board, false);

        assertTrue(game.isWon(), "With a board containing a 2048 tile, isWon must return true");
        assertFalse(game.isLost(), "With a board containing a 2048 tile, isLost must return false when not blocked");

    }

}