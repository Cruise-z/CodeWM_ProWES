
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
        // Main.main does not leave any state for testing, so we focus on Game initialization
        int[][] board = game.getBoard();
        int zeroCount = 0;
        int nonZeroCount = 0;

        for (int[] row : board) {
            for (int num : row) {
                if (num == 0) {
                    zeroCount++;
                } else {
                    nonZeroCount++;
                }
            }
        }

        assertEquals(14, zeroCount, "There should be exactly 14 zero cells initially.");
        assertEquals(2, nonZeroCount, "There should be exactly 2 non-zero cells initially.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a known board state with no spawn enabled
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left, which should result in a single merge
        assertTrue(game.move(Main.Direction.LEFT), "Move left should return true since a merge occurred.");

        // Verify the board state post-move
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "The board state does not match expected after a single merge.");

        // Verify the score increased correctly
        assertEquals(4, game.getScore(), "Score should be 4 after merging 2 and 2.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a known board state with spawn enabled
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left, which should be a no-op
        assertFalse(game.move(Main.Direction.LEFT), "Move left should return false since no tiles merged.");

        // Verify the board state remains unchanged
        assertArrayEquals(fixtureBoard, game.getBoard(), "The board state should remain unchanged for a no-op move.");

        // Verify the score remained unchanged
        assertEquals(0, game.getScore(), "Score should remain 0 for a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Setup a known board state with win condition
        int[][] fixtureBoard = {
            {1024, 256, 64, 0},
            {128, 2048, 32, 0},
            {16, 8, 4, 0},
            {2, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check for win condition
        assertTrue(game.isWon(), "The game should be won with a 2048 tile present and spawn disabled.");
    }
}