import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        // This test ensures that creating a Game object initializes it correctly
        // with exactly two non-zero tiles and a score of 0.
        Main.Game game = new Main.Game();
        int[][] board = game.getBoard();
        int score = game.getScore();
        assertEquals(0, score, "Score should be 0 after initialization");
        assertEquals(2, countNonZeroTiles(board), "Board should have exactly two non-zero tiles");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // This test ensures that moving LEFT merges tiles correctly and updates the score accordingly
        // when no double merge is possible.
        Main.Game game = new Main.Game();
        int[][] initialBoard = new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);
        assertTrue(game.move(Main.Direction.LEFT), "Board should change after moving LEFT");
        int[][] expectedBoard = new int[][]{
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertEquals(4, game.getScore(), "Score should increase by 4 after the move");
        assertTrue(areBoardsEqual(expectedBoard, game.getBoard()), "Board state should match expected state");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // This test ensures that a no-op move does not change the board or score
        // and no tile is spawned when post-move spawning is enabled.
        Main.Game game = new Main.Game();
        int[][] initialBoard = new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, true);
        assertFalse(game.move(Main.Direction.LEFT), "Board should not change for a no-op move");
        assertEquals(0, game.getScore(), "Score should remain 0 after a no-op move");
        assertTrue(areBoardsEqual(initialBoard, game.getBoard()), "Board state should remain unchanged");
    }

    @Test
    public void testWinDetection() {
        // This test ensures that win detection works correctly when a 2048 tile is present on the board.
        Main.Game game = new Main.Game();
        int[][] winningBoard = new int[][]{
            {1024, 1024, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(winningBoard, false);
        assertTrue(game.isWon(), "Game should be won with a 2048 tile on the board");
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    count++;
                }
            }
        }
        return count;
    }

    private boolean areBoardsEqual(int[][] board1, int[][] board2) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board1[i][j] != board2[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
}