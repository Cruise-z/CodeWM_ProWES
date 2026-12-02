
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
        // Main.main does not change game state directly; just creating a Game
        Main.main(new String[]{});
        assertFalse(isGameStateEmpty(game));

        // Check that the board has exactly two non-zero tiles and score is 0
        int[][] board = game.getBoard();
        int nonZeroTilesCount = countNonZeroTiles(board);
        assertEquals(2, nonZeroTilesCount);

        // Check that the score is initially 0
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a board state: row [2,2,2,0]
        int[][] boardState = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false); // spawn Disabled

        // Make a move: LEFT
        boolean isBoardChanged = game.move(Main.Direction.LEFT);
        assertTrue(isBoardChanged);

        // Check the result of the board after merging
        int[][] resultingBoard = game.getBoard();
        int[] expectedMergedRow = {4, 2, 0, 0};
        assertArrayEquals(expectedMergedRow, resultingBoard[0]);

        // Check that the score was increased
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a board state: row [2,0,0,0]
        int[][] boardState = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, true); // spawn Enabled

        // Make a move: LEFT
        boolean isBoardChanged = game.move(Main.Direction.LEFT);
        assertFalse(isBoardChanged);

        // Check the result of the board after merging
        int[][] resultingBoard = game.getBoard();
        int[] expectedMergedRow = {2, 0, 0, 0};
        assertArrayEquals(expectedMergedRow, resultingBoard[0]);

        // Check that the score was not changed
        assertEquals(0, game.getScore());

        // Check that the board state did not change because no move happens, hence no spawn should occur
        boardState = game.getBoard();
        for (int r = 1; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                assertEquals(0, boardState[r][c]);
            }
        }
    }

    @Test
    public void testWinDetection() {
        // Setup a board state: a 2048 tile
        int[][] boardState = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false); // spawn Disabled

        // Check that the game reports winning because of the 2048 tile
        assertTrue(game.isWon());
    }

    private boolean isGameStateEmpty(Main.Game game) {
        int[][] board = game.getBoard();
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    count++;
                }
            }
        }
        return count;
    }
}