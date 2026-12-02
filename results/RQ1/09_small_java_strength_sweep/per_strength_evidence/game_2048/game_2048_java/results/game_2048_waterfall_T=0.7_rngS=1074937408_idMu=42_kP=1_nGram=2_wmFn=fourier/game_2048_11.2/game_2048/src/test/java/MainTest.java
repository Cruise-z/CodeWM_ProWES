import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        // This test ensures that Main.main() initializes a Game correctly
        // with exactly two non-zero tiles and score of 0.
        Main.main(new String[]{});
        Main.Game game = new Main.Game();
        int[][] board = game.getBoard();
        int score = game.getScore();
        assertEquals(0, score, "Score should be 0 after initialization");
        assertEquals(2, countNonZeroTiles(board), "Board should have exactly two non-zero tiles");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // This test ensures that a move in a given direction performs a single merge
        // per tile per move and updates the score accordingly. No additional tile should spawn.
        Main.Game game = new Main.Game();
        int[][] initialBoard = new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);
        assertTrue(game.move(Main.Direction.LEFT), "Move should return true as board changes");
        int[][] expectedBoard = new int[][]{
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertEquals(4, game.getScore(), "Score should increase by 4 after the move");
        assertTrue(areBoardsEqual(expectedBoard, game.getBoard()), "Board state should match expected state after the move");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // This test ensures that a no-op move does not change the board or score
        // and no tile is spawned.
        Main.Game game = new Main.Game();
        int[][] initialBoard = new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, true);
        assertFalse(game.move(Main.Direction.LEFT), "Move should return false as board does not change");
        assertEquals(0, game.getScore(), "Score should remain 0 after the move");
        assertTrue(areBoardsEqual(initialBoard, game.getBoard()), "Board state should remain unchanged after the move");
    }

    @Test
    public void testWinDetection() {
        // This test ensures that win detection is accurate when a tile of value 2048 exists.
        Main.Game game = new Main.Game();
        int[][] winningBoard = new int[][]{
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(winningBoard, false);
        assertTrue(game.isWon(), "isWon() should return true as a 2048 tile exists");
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