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

        assertTrue(areBoardsEqual(expectedBoard, actualBoard), "Board after move LEFT must match the expected state.");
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

        assertTrue(areBoardsEqual(board, actualBoard), "Board after move LEFT must remain unchanged.");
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

    private boolean areBoardsEqual(int[][] board1, int[][] board2) {
        if (board1.length != board2.length) return false;
        if (board1[0].length != board2[0].length) return false;

        for (int i = 0; i < board1.length; i++) {
            for (int j = 0; j < board1[0].length; j++) {
                if (board1[i][j] != board2[i][j]) return false;
            }
        }

        return true;
    }
}