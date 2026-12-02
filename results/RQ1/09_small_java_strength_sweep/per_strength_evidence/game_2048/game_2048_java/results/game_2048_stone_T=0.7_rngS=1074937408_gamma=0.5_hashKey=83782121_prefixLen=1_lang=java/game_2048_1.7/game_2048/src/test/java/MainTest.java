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
        // Main.main does not affect the state of the game, so we just verify the initial state of a new Game object.
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;

        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "Initial state should have exactly two non-zero tiles.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
        assertFalse(game.isWon(), "Game should not be won initially.");
        assertFalse(game.isLost(), "Game should not be lost initially.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Disable spawn to ensure no new tiles are added during the test.
        game.setBoardFixture(new int[][]{
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false);

        assertTrue(game.move(Main.Direction.LEFT), "Moving LEFT should change the board.");

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after moving LEFT should match expected state.");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging two 2's.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Enable spawn to ensure no new tiles are added on a no-op move.
        game.setBoardFixture(new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, true);

        assertFalse(game.move(Main.Direction.LEFT), "Moving LEFT on a single tile should not change the board.");

        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after no-op LEFT move should remain unchanged.");
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Disable spawn to ensure no new tiles are added during the test.
        game.setBoardFixture(new int[][]{
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false);

        assertTrue(game.isWon(), "Game should be won with a 2048 tile present.");
        assertFalse(game.isLost(), "Game should not be lost if a win condition is met.");
    }
}