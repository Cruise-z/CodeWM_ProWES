
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        // Initialize a new game before each test
        game = new Main.Game();
    }

    @Test
    void testMainAndInitialStateInvariant() {
        // Test A01: Main.main does not change behavior and does not leave any static state
        Main.main(new String[]{});
        // No assertions needed for main as per the problem statement

        // Test A02, A04, A05: Initial state has exactly two non-zero tiles and score is 0
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // Test A02, A10, A08, A04, A05: With fixture row [2,2,2,0] and spawn disabled, move LEFT results in row [4,2,0,0] and score increases by 4
        int[][] boardFixture = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should change the board.");

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match expected state after move LEFT.");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging tiles in a single move.");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // Test A02, A10, A08, A04, A05: With fixture row [2,0,0,0] and spawn enabled, move LEFT is a no-op: board unchanged and score unchanged (0)
        int[][] boardFixture = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should not change the board.");

        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should remain unchanged after no-op move LEFT.");
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move.");
    }

    @Test
    void testWinDetection() {
        // Test A02, A10, A06: With a board containing a 2048 tile and spawn disabled, isWon() returns true deterministically
        int[][] boardFixture = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        assertTrue(game.isWon(), "isWon() should return true when a 2048 tile is present.");
    }
}