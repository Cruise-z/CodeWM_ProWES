
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // Main.main does not affect game state directly, so we just ensure the game object is correctly initialized.
        assertEquals(0, game.getScore());
        assertTrue(game.getBoard().length == 4);
        assertTrue(game.getBoard()[0].length == 4);

        int nonZeroTileCount = 0;
        for (int[] row : game.getBoard()) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount);
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture with a known state for testing
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left and verify the result
        boolean moved = game.move(Main.Direction.LEFT);
        assertTrue(moved);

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
        // Set a fixture with a known state for testing
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left and verify the result
        boolean moved = game.move(Main.Direction.LEFT);
        assertFalse(moved);

        // Verify the board and score remain unchanged
        assertTrue(Arrays.deepEquals(fixtureBoard, game.getBoard()));
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a winning state for testing
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check if the game is won
        assertTrue(game.isWon());
    }
}