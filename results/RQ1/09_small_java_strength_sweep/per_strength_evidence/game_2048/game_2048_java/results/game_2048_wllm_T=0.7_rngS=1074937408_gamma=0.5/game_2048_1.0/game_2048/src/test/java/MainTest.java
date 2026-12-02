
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
        for (int[] row : game.getBoard()) {
            assertEquals(4, row.length);
        }
        // Ensure there are exactly two non-zero tiles.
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
        // Set up a fixture where a single move left results in a merge with no double merges.
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left.
        boolean moved = game.move(Main.Direction.LEFT);
        assertTrue(moved);

        // Verify the board state.
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify the score increased by 4.
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture where moving left is a no-op.
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left.
        boolean moved = game.move(Main.Direction.LEFT);
        assertFalse(moved);

        // Verify the board state remains unchanged.
        assertArrayEquals(fixtureBoard, game.getBoard());

        // Verify the score remains unchanged.
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture containing a 2048 tile.
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check if the game is won.
        assertTrue(game.isWon());
    }
}