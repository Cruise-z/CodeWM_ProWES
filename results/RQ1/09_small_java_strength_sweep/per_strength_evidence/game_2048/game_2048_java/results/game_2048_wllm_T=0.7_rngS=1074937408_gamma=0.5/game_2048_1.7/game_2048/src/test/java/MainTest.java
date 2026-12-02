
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
        // Set up a board fixture with a single row that can be merged left
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic testing

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should change the board");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging");

        // Verify the board state after the merge
        int[][] expectedBoardAfterMerge = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoardAfterMerge, game.getBoard());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a board fixture where moving left is a no-op
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true); // Enable spawn for deterministic testing

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should be a no-op");
        assertEquals(0, game.getScore(), "Score should remain 0");

        // Verify the board state remains unchanged
        int[][] expectedBoardAfterNoOp = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoardAfterNoOp, game.getBoard());
    }

    @Test
    public void testWinDetection() {
        // Set up a board fixture with a 2048 tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic testing

        assertTrue(game.isWon(), "The game should be won with a 2048 tile present");
    }

    private void assertArrayEquals(int[][] expected, int[][] actual) {
        assertEquals(expected.length, actual.length, "Number of rows should match");
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], actual[i], "Row " + i + " should match");
        }
    }
}