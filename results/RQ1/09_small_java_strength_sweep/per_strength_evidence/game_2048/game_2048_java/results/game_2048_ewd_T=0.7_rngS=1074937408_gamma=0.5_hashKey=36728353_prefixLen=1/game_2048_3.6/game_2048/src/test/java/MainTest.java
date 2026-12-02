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
        for (int i = 0; i < Main.Game.BOARD_SIZE; i++) {
            for (int j = 0; j < Main.Game.BOARD_SIZE; j++) {
                if (board[i][j] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount); // Exactly two non-zero tiles
        assertEquals(0, score); // Score is 0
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

        boolean moved = game.move(Main.Direction.LEFT);

        assertTrue(moved, "Move was expected to change the board");

        int[][] expectedBoard = new int[][]{
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int score = game.getScore();

        assertTrue(areBoardsEqual(expectedBoard, game.getBoard()));
        assertEquals(4, score, "Score should increase by 4");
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

        assertFalse(moved, "Move was expected to be a no-op");

        int score = game.getScore();

        assertTrue(areBoardsEqual(board, game.getBoard()));
        assertEquals(0, score, "Score should remain unchanged at 0");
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

        boolean won = game.isWon();

        assertTrue(won, "Game should be in a won state");
    }

    private boolean areBoardsEqual(int[][] board1, int[][] board2) {
        if (board1.length != board2.length || board1[0].length != board2[0].length) {
            return false;
        }
        for (int i = 0; i < board1.length; i++) {
            for (int j = 0; j < board1[0].length; j++) {
                if (board1[i][j] != board2[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
}