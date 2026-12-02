import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        // This test ensures that creating a new Game object initializes the board with exactly two non-zero tiles
        // and the score is 0.
        Main.Game game = new Main.Game();
        int[][] board = game.getBoard();
        int score = game.getScore();
        assertEquals(0, score, "Score should be 0 after initialization");
        assertEquals(2, countNonZeroTiles(board), "Exactly two non-zero tiles should be present on the board");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // This test ensures that a single move in a specific direction results in a single merge per tile per move,
        // and the score is correctly accumulated.
        Main.Game game = new Main.Game();
        game.setBoardFixture(new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);
        assertTrue(game.move(Main.Direction.LEFT), "Move should return true as the board changes");
        int[][] expectedBoard = new int[][]{
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertEquals(expectedBoard, game.getBoard(), "Board state should match expected state after move");
        assertEquals(4, game.getScore(), "Score should increase by 4 after the move");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // This test ensures that a no-op move does not change the board or score, and no tile is spawned.
        Main.Game game = new Main.Game();
        game.setBoardFixture(new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, true);
        assertFalse(game.move(Main.Direction.LEFT), "Move should return false as the board does not change");
        int[][] expectedBoard = new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertEquals(expectedBoard, game.getBoard(), "Board state should remain unchanged after no-op move");
        assertEquals(0, game.getScore(), "Score should remain unchanged after no-op move");
    }

    @Test
    public void testWinDetection() {
        // This test ensures that the game correctly detects a win condition when a 2048 tile is present on the board.
        Main.Game game = new Main.Game();
        game.setBoardFixture(new int[][]{
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);
        assertTrue(game.isWon(), "Game should be won when a 2048 tile is present");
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

    private void assertEquals(int[][] expected, int[][] actual, String message) {
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], actual[i], message);
        }
    }
}