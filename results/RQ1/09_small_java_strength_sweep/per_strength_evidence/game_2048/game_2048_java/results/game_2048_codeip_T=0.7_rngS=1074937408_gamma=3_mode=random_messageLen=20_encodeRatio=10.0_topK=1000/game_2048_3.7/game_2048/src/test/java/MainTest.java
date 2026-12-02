
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        game = new Main.Game();
    }

    @Test
    void testMainAndInitialStateInvariant() {
        // A01, A02, A04, A05
        // Verify that after creating a Game, board has exactly two non-zero tiles and score is 0.
        int[][] board = game.getBoard();
        int nonZeroCount = 0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(2, nonZeroCount, "Board should have exactly two non-zero tiles initially");
        assertEquals(0, game.getScore(), "Score should be 0 initially");
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // A02, A10, A08, A04, A05
        // Verify that with fixture row [2,2,2,0] and spawn disabled, move LEFT results in row [4,2,0,0] and score increases by 4.
        // No additional spawn occurs.
        int[][] board = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(board, false);
        assertTrue(game.move(Main.Direction.LEFT), "Move should change the board");

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match expected state after move LEFT");
        assertEquals(4, game.getScore(), "Score should increase by 4");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // A02, A10, A08, A04, A05
        // Verify that with fixture row [2,0,0,0] and spawn enabled, move LEFT is a no-op: board unchanged and score unchanged (0).
        // No tile spawns on a no-op.
        int[][] board = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(board, true);
        assertFalse(game.move(Main.Direction.LEFT), "Move should NOT change the board");

        assertArrayEquals(board, game.getBoard(), "Board should remain unchanged after no-op move LEFT");
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move LEFT");
    }

    @Test
    void testWinDetection() {
        // A02, A10, A06
        // Verify that with a board containing a 2048 tile and spawn disabled, isWon() returns true.
        int[][] board = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(board, false);

        assertTrue(game.isWon(), "Game should be won with a 2048 tile present");
    }
}