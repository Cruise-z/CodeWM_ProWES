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
        // Set a fixture with a known state
        game.setBoardFixture(new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Move left
        assertTrue(game.move(Main.Direction.LEFT));

        // Verify the board state after the move
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify the score
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture with a known state
        game.setBoardFixture(new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, true);

        // Move left, which should be a no-op
        assertFalse(game.move(Main.Direction.LEFT));

        // Verify the board state remains the same
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify the score remains the same
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a winning state
        game.setBoardFixture(new int[][]{
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Check if the game is won
        assertTrue(game.isWon());
    }

    private void assertArrayEquals(int[][] expected, int[][] actual) {
        assertEquals(expected.length, actual.length);
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], actual[i]);
        }
    }
}