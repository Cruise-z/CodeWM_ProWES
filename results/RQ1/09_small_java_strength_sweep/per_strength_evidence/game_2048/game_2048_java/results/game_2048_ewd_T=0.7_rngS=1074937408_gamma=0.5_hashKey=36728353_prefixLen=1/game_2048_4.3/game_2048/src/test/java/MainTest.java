import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

        int nonZeroTileCount = 0;
        for (int row = 0; row < Main.Game.BOARD_SIZE; row++) {
            for (int col = 0; col < Main.Game.BOARD_SIZE; col++) {
                if (board[row][col] != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "Initial state must have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score must be 0.");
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
        int[][] afterMove = game.getBoard();

        assertTrue(moved, "Move LEFT must change the board with a fixture that enables movement.");
        int[][] expectedBoard = new int[][]{
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertTrue(areBoardsEqual(afterMove, expectedBoard), "Incorrect board result after move LEFT.");
        assertEquals(4, game.getScore(), "Incorrect score accumulation after move LEFT.");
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

        assertFalse(moved, "Move LEFT must not change board with a fixture that does no movement.");
        assertTrue(areBoardsEqual(afterMove, board), "Incorrect board result for no-op LEFT move.");
        assertEquals(0, game.getScore(), "Incorrect score for no-op LEFT move.");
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

        assertTrue(game.isWon(), "Win status must be correctly detected when a tile is at least 2048.");
    }

    private boolean areBoardsEqual(int[][] board1, int[][] board2) {
        if (board1.length != board2.length || board1[0].length != board2[0].length) {
            return false;
        }
        for (int row = 0; row < Main.Game.BOARD_SIZE; row++) {
            for (int col = 0; col < Main.Game.BOARD_SIZE; col++) {
                if (board1[row][col] != board2[row][col]) {
                    return false;
                }
            }
        }
        return true;
    }
}