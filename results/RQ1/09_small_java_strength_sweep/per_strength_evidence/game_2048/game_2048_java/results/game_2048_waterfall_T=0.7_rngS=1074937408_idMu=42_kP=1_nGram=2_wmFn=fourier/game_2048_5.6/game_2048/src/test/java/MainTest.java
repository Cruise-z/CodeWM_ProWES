import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        // This test ensures that Main.main constructs a Game object with the correct initial state.
        // Since Main.main doesn't return anything or affect state, we test the Game object directly.
        Main.Game game = new Main.Game();

        // Assert that the score is 0
        assertEquals(0, game.getScore());

        // Assert that there are exactly two non-zero tiles
        int nonZeroTileCount = 0;
        for (int[] row : game.getBoard()) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount);
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // This test ensures that a single move merges tiles correctly and updates the score accordingly.
        // Disable spawn to isolate the test.
        Main.Game game = new Main.Game();
        game.setBoardFixture(new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Move left and check the resulting board and score
        assertTrue(game.move(Main.Direction.LEFT));

        int[][] expectedBoard = new int[][]{
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        // Assert the board state
        assertArrayEquals(expectedBoard, game.getBoard());

        // Assert the score (only the merged tiles' value should be added to the score)
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // This test ensures that a no-op move does not change the board or score, and no tile is spawned.
        // Enable spawn to ensure it does not occur on a no-op move.
        Main.Game game = new Main.Game();
        game.setBoardFixture(new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, true);

        // Move left and check the resulting board and score
        assertFalse(game.move(Main.Direction.LEFT));

        int[][] expectedBoard = new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        // Assert the board state
        assertArrayEquals(expectedBoard, game.getBoard());

        // Assert the score (no change since it's a no-op move)
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // This test ensures that win detection works correctly when a 2048 tile is present.
        // Disable spawn to isolate the test.
        Main.Game game = new Main.Game();
        game.setBoardFixture(new int[][]{
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Assert that the game is won
        assertTrue(game.isWon());
    }
}