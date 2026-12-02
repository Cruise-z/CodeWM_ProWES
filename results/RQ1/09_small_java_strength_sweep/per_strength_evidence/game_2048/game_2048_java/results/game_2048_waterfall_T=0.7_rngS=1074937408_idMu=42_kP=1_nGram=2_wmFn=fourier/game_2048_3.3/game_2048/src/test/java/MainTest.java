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
        // This test ensures that a single move in a specific direction results in a single merge and the correct score increment.
        // Disable spawn to ensure no new tiles are added during the test.
        Main.Game game = new Main.Game();
        game.setBoardFixture(new int[][]{{2, 2, 2, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, false);
        assertTrue(game.move(Main.Direction.LEFT), "Move should return true as the board changes");
        int[][] expectedBoard = {{4, 2, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        assertEquals(expectedBoard, game.getBoard(), "Board state should match expected state after move");
        assertEquals(4, game.getScore(), "Score should increase by 4 after the move");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // This test ensures that a no-op move does not change the board or score and no new tile is spawned.
        Main.Game game = new Main.Game();
        game.setBoardFixture(new int[][]{{2, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, true);
        assertFalse(game.move(Main.Direction.LEFT), "Move should return false as the board does not change");
        int[][] expectedBoard = {{2, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        assertEquals(expectedBoard, game.getBoard(), "Board state should remain unchanged after no-op move");
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move");
    }

    @Test
    public void testWinDetection() {
        // This test ensures that the win detection mechanism works correctly when a tile of value 2048 is present on the board.
        Main.Game game = new Main.Game();
        game.setBoardFixture(new int[][]{{2048, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, false);
        assertTrue(game.isWon(), "Game should be won if there is a tile with value 2048");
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
        if (!Arrays.deepEquals(expected, actual)) {
            fail(message + ": expected " + Arrays.deepToString(expected) + " but was " + Arrays.deepToString(actual));
        }
    }
}