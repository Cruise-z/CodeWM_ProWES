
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
        // Test that after creating a Game, board has exactly two non-zero tiles and score is 0.
        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount, "Initial board should have exactly two non-zero tiles.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture where a single merge is possible without double merging and check score.
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic testing.

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should change the board.");
        int[][] expectedBoardAfterMove = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoardAfterMove, game.getBoard(), "Board should match expected state after move LEFT.");
        assertEquals(4, game.getScore(), "Score should increase by 4 after move LEFT.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture where a move is a no-op and check that board and score remain unchanged.
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true); // Enable spawn for deterministic testing.

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should be a no-op.");
        assertArrayEquals(fixtureBoard, game.getBoard(), "Board should remain unchanged after a no-op move LEFT.");
        assertEquals(0, game.getScore(), "Score should remain 0 after a no-op move LEFT.");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a 2048 tile and check that isWon() returns true.
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic testing.

        assertTrue(game.isWon(), "isWon() should return true when a 2048 tile is present.");
    }
}