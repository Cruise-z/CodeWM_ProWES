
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
        // Main.main does not affect the tests, so we focus on the Game object.
        int[][] board = game.getBoard();
        int nonZeroTiles = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTiles++;
                }
            }
        }
        assertEquals(2, nonZeroTiles, "There should be exactly two non-zero tiles.");
        assertEquals(0, game.getScore(), "Score should be 0 initially.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a fixture where a single move will merge two tiles and not double merge.
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        assertTrue(game.move(Main.Direction.LEFT), "Move should change the board.");
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match expected state after move.");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging two tiles of value 2.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture where a move will be a no-op.
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        assertFalse(game.move(Main.Direction.LEFT), "Move should not change the board.");
        assertArrayEquals(fixture, game.getBoard(), "Board should remain unchanged after no-op move.");
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move.");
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
        game.setBoardFixture(fixture, false);

        assertTrue(game.isWon(), "Game should be won with a tile value of 2048.");
    }
}