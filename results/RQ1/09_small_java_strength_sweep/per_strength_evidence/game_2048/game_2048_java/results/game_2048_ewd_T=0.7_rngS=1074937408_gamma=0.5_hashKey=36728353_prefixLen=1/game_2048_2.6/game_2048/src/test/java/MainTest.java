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
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "Initial state must have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score must be zero.");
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

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT must change the board.");

        int[][] expectedBoard = new int[][]{
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();

        assertArrayEquals(expectedBoard[0], actualBoard[0], "First row after move LEFT must match the expected state.");
        assertArrayEquals(expectedBoard[1], actualBoard[1], "Second row after move LEFT must match the expected state.");
        assertArrayEquals(expectedBoard[2], actualBoard[2], "Third row after move LEFT must match the expected state.");
        assertArrayEquals(expectedBoard[3], actualBoard[3], "Fourth row after move LEFT must match the expected state.");
        
        assertEquals(4, game.getScore(), "Score after move LEFT must increase by 4.");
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

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT must not change the board.");

        int[][] actualBoard = game.getBoard();

        assertArrayEquals(board[0], actualBoard[0], "First row after move LEFT must remain unchanged.");
        assertArrayEquals(board[1], actualBoard[1], "Second row after move LEFT must remain unchanged.");
        assertArrayEquals(board[2], actualBoard[2], "Third row after move LEFT must remain unchanged.");
        assertArrayEquals(board[3], actualBoard[3], "Fourth row after move LEFT must remain unchanged.");
        
        assertEquals(0, game.getScore(), "Score after move LEFT must remain unchanged.");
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

        assertTrue(game.isWon(), "With a board containing a 2048 tile, isWon() must return true.");
    }
}