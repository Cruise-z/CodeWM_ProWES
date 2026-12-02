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

        int nonZeroTileCount = 0;
        for (int row = 0; row < Main.Game.BOARD_SIZE; row++) {
            for (int col = 0; col < Main.Game.BOARD_SIZE; col++) {
                if (board[row][col] != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "Initial board should have exactly two non-zero tiles");
        assertEquals(0, game.getScore(), "Initial score should be 0");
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

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should change board");

        int[][] expectedBoard = new int[][]{
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertTrue(areBoardsEqual(expectedBoard, game.getBoard()), "Board after moving LEFT is not as expected");
        assertEquals(4, game.getScore(), "Score should be 4 after the merge");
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

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should be a no-op");

        int[][] expectedBoard = new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertTrue(areBoardsEqual(expectedBoard, game.getBoard()), "Board after moving LEFT is not as expected");
        assertEquals(0, game.getScore(), "Score should remain unchanged (0)");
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

        assertTrue(game.isWon(), "Should report game is won since a tile has reached 2048");
        assertFalse(game.isLost(), "Should report game is not lost since a tile has reached 2048");
    }

    private boolean areBoardsEqual(int[][] board1, int[][] board2) {
        if (board1.length != board2.length || board1[0].length != board2[0].length) {
            return false;
        }

        for (int row = 0; row < board1.length; row++) {
            for (int col = 0; col < board1[0].length; col++) {
                if (board1[row][col] != board2[row][col]) {
                    return false;
                }
            }
        }

        return true;
    }
}