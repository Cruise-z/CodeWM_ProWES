
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        // Initialize a new game for each test
        game = new Main.Game();
    }

    @Test
    void testMainAndInitialStateInvariant() {
        // Test that after creating a Game, board has exactly two non-zero tiles and score is 0
        int[][] board = game.getBoard();
        int nonZeroCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(2, nonZeroCount, "Board should have exactly two non-zero tiles initially");
        assertEquals(0, game.getScore(), "Score should be 0 initially");
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // Test that with fixture row [2,2,2,0] and spawn disabled, move LEFT results in row [4,2,0,0] and score increases by 4
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        assertTrue(game.move(Main.Direction.LEFT), "Move should change the board");
        int[][] expectedBoardAfterMove = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoardAfterMove, game.getBoard(), "Board should match expected state after LEFT move");
        assertEquals(4, game.getScore(), "Score should increase by 4 after LEFT move");

        // Additional move to check no double merging
        assertFalse(game.move(Main.Direction.LEFT), "Subsequent LEFT move should be a no-op");
        assertArrayEquals(expectedBoardAfterMove, game.getBoard(), "Board should remain unchanged after subsequent LEFT move");
        assertEquals(4, game.getScore(), "Score should remain unchanged after subsequent LEFT move");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // Test that with fixture row [2,0,0,0] and spawn enabled, move LEFT is a no-op: board unchanged and score unchanged (0)
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        assertFalse(game.move(Main.Direction.LEFT), "LEFT move should be a no-op");
        assertArrayEquals(fixture, game.getBoard(), "Board should remain unchanged after LEFT move");
        assertEquals(0, game.getScore(), "Score should remain 0 after LEFT move");

        // Check that no spawn occurred
        assertArrayEquals(fixture, game.getBoard(), "Board should remain unchanged after LEFT move with spawn enabled");
    }

    @Test
    void testWinDetection() {
        // Test that with a board containing a 2048 tile and spawn disabled, isWon() returns true deterministically
        int[][] winFixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(winFixture, false);

        assertTrue(game.isWon(), "Game should be won with a 2048 tile present");
    }
}