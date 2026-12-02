import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        // This test ensures that Main.main constructs a Game object with the correct initial state.
        // The board should have exactly two non-zero tiles, and the score should be 0.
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
        // This test ensures that moving LEFT merges tiles correctly and updates the score accordingly.
        // With the fixture row [2,2,2,0], moving LEFT should result in [4,2,0,0] and increase the score by 4.
        // Post-move spawning is disabled to isolate the test.
        Main.Game game = new Main.Game();
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);
        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should return true as the board changes");
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        assertEquals(4, game.getScore(), "Score should be 4 after the move");
        assertArrayEquals(expectedBoard, actualBoard, "Board state should match expected after the move");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // This test ensures that a no-op move does not change the board or score, and no tile is spawned.
        // With the fixture row [2,0,0,0], moving LEFT should be a no-op and the score should remain 0.
        // Post-move spawning is enabled, but since it's a no-op move, no tile should spawn.
        Main.Game game = new Main.Game();
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);
        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should return false as the board does not change");
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        assertEquals(0, game.getScore(), "Score should remain 0 after the no-op move");
        assertArrayEquals(expectedBoard, actualBoard, "Board state should remain unchanged after the no-op move");
    }

    @Test
    public void testWinDetection() {
        // This test ensures that the win condition is detected correctly.
        // With a board containing a 2048 tile and post-move spawning disabled, isWon() should return true.
        Main.Game game = new Main.Game();
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);
        assertTrue(game.isWon(), "isWon() should return true as the board contains a 2048 tile");
    }
}