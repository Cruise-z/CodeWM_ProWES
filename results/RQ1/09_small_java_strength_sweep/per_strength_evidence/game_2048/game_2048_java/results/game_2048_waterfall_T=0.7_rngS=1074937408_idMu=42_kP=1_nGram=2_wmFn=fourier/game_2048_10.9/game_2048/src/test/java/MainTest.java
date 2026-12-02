import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        // This test ensures that creating a Game object initializes it correctly
        // according to the specified invariants.
        Main.Game game = new Main.Game();

        // Assert that the score is 0 after initialization.
        assertEquals(0, game.getScore());

        // Assert that exactly two non-zero tiles are present.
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
        // This test ensures that a single move performs only one merge per tile
        // and updates the score accordingly.

        // Create a new game and set a deterministic board fixture.
        Main.Game game = new Main.Game();
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false); // Disable spawn after move.

        // Move left.
        assertTrue(game.move(Main.Direction.LEFT));

        // Assert the new state and score.
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertTrue(Arrays.deepEquals(expectedBoard, game.getBoard()));
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // This test ensures that a no-op move does not change the board or score
        // and does not trigger a tile spawn.

        // Create a new game and set a deterministic board fixture.
        Main.Game game = new Main.Game();
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true); // Enable spawn after move.

        // Move left.
        assertFalse(game.move(Main.Direction.LEFT));

        // Assert the new state and score.
        assertTrue(Arrays.deepEquals(fixture, game.getBoard()));
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // This test ensures that the win detection mechanism works correctly
        // when a 2048 tile is present on the board.

        // Create a new game and set a deterministic board fixture with a 2048 tile.
        Main.Game game = new Main.Game();
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false); // Disable spawn after move.

        // Assert that the game is won.
        assertTrue(game.isWon());
    }
}