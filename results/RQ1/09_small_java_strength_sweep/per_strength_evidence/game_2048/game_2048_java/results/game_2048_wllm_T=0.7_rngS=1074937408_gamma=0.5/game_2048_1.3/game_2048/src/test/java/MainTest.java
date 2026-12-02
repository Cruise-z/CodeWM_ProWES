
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
        // Main.main does not affect game state directly, so we just ensure the game initializes correctly.
        assertEquals(0, game.getScore(), "Initial score should be 0");
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles in the initial state");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a fixture where a single merge should occur.
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false); // Disable spawn for deterministic testing.

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should change the board");
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match expected after LEFT move with single merge");
        assertEquals(4, game.getScore(), "Score should increase by 4 after the merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture where no move should occur.
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true); // Enable spawn for testing no-op behavior.

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should be a no-op");
        assertArrayEquals(fixture, game.getBoard(), "Board should remain unchanged after LEFT no-op move");
        assertEquals(0, game.getScore(), "Score should remain unchanged after LEFT no-op move");
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture where a win condition is met.
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false); // Disable spawn for deterministic testing.

        assertTrue(game.isWon(), "isWon() should return true when a 2048 tile is present");
    }
}