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
        assertEquals(0, score, "Initial score should be 0");

        // Count the number of non-zero tiles
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Exactly two non-zero tiles should be present on the initial board");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // This test ensures that moving LEFT merges tiles correctly
        // with no double merges and updates the score accordingly.
        Main.Game game = new Main.Game();
        int[][] initialBoard = new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);
        assertTrue(game.move(Main.Direction.LEFT), "Board should change after the move");

        int[][] expectedBoard = new int[][]{
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        assertEquals(4, game.getScore(), "Score should increase by 4 after the move");
        assertArrayEquals(expectedBoard, actualBoard, "Board state should match expected after the move");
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
        assertFalse(game.move(Main.Direction.LEFT), "Board should not change for a no-op move");

        int[][] actualBoard = game.getBoard();
        assertEquals(0, game.getScore(), "Score should remain 0 after a no-op move");
        assertArrayEquals(initialBoard, actualBoard, "Board state should remain unchanged after a no-op move");
    }

    @Test
    public void testWinDetection() {
        // This test ensures that win detection works correctly
        // when there is a 2048 tile on the board.
        Main.Game game = new Main.Game();
        int[][] winningBoard = new int[][]{
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(winningBoard, false);
        assertTrue(game.isWon(), "Game should be won with a 2048 tile on the board");
    }
}