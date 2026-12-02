import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        // This test ensures that Main.main constructs a Game object with exactly two non-zero tiles and score 0.
        Main.main(new String[]{});
        Main.Game game = new Main.Game();
        int[][] board = game.getBoard();
        int score = game.getScore();
        assertEquals(0, score, "Score should be 0 after initialization");
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles after initialization");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // This test ensures that a single move left merges tiles correctly and updates the score accordingly.
        Main.Game game = new Main.Game();
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);
        assertTrue(game.move(Main.Direction.LEFT), "Move left should return true as the board changes");
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        assertEquals(4, game.getScore(), "Score should increase by 4 after the move");
        assertArrayEquals(expectedBoard, actualBoard, "Board state should match expected after move left");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // This test ensures that a no-op move does not change the board or score, and no tile is spawned.
        Main.Game game = new Main.Game();
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);
        assertFalse(game.move(Main.Direction.LEFT), "Move left should return false as the board does not change");
        int[][] actualBoard = game.getBoard();
        assertEquals(0, game.getScore(), "Score should remain 0 after the no-op move");
        assertArrayEquals(fixture, actualBoard, "Board state should remain unchanged after the no-op move");
    }

    @Test
    public void testWinDetection() {
        // This test ensures that win detection works correctly when a 2048 tile is present on the board.
        Main.Game game = new Main.Game();
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);
        assertTrue(game.isWon(), "isWon should return true as there is a 2048 tile on the board");
    }
}