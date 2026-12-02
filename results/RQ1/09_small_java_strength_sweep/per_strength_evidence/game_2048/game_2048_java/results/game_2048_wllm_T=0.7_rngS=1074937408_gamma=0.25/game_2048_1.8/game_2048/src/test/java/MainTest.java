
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
        // Main.main does not affect the tests, so we focus on the Game object directly
        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;
        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, game.getScore(), "Score should be 0 at the start.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a board fixture with a known state
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic testing
        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should result in a change on the board.");
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match the expected state after merging.");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a board fixture with a known state that results in a no-op move
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true); // Enable spawn for deterministic testing
        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should be a no-op.");
        assertArrayEquals(fixtureBoard, game.getBoard(), "Board should remain unchanged after a no-op move.");
        assertEquals(0, game.getScore(), "Score should remain unchanged after a no-op move.");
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
        assertTrue(game.isWon(), "Game should be won with a 2048 tile present.");
    }
}