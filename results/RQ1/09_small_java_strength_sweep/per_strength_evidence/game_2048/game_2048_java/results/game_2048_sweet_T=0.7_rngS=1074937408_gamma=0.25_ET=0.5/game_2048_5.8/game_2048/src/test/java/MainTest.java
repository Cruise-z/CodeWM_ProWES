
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
        int nonZeroTilesCount = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup board [2,2,2,0] with spawn disabled
        int[][] boardState = new int[][]{{2, 2, 2, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        game.setBoardFixture(boardState, false);

        // Move left, which should result in [4,2,0,0]
        assertTrue(game.move(Main.Direction.LEFT));
        int[][] boardAfterMove = game.getBoard();
        assertArrayEquals(new int[]{4, 2, 0, 0}, boardAfterMove[0]);
        // Check that the score was only incremented by 4 for merging
        assertEquals(4, game.getScore());

        // No extra spawn should have occurred
        for (int r = 1; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                assertEquals(0, boardAfterMove[r][c]);
            }
        }
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup board [2,0,0,0] with spawn enabled
        int[][] boardState = new int[][]{{2, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        game.setBoardFixture(boardState, true);

        // No changes in this state moving left, so move() should remain state the same
        assertFalse(game.move(Main.Direction.LEFT));
        int[][] boardAfterMove = game.getBoard();
        assertArrayEquals(boardState, boardAfterMove);

        // Check that the score was not changed since there were no merges
        assertEquals(0, game.getScore());

        // No extra spawn should have occurred
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                assertEquals(boardState[r][c], boardAfterMove[r][c]);
            }
        }
    }

    @Test
    public void testWinDetection() {
        // Setup board [2048,0,0,0] with spawn disabled
        int[][] boardState = new int[][]{{2048, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        game.setBoardFixture(boardState, false);

        // Check that isWon returns true when 2048 exists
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
}