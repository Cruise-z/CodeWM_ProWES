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
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture row [2,2,2,0] and disable spawn.
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Move LEFT and check the result.
        assertTrue(game.move(Main.Direction.LEFT));

        // Expected row after move is [4, 2, 0, 0] and score should be 4.
        board = game.getBoard();
        assertEquals(4, board[0][0]);
        assertEquals(2, board[0][1]);
        assertEquals(0, board[0][2]);
        assertEquals(0, board[0][3]);
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture row [2,0,0,0] and enable spawn.
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        // Move LEFT which should be a no-op.
        assertFalse(game.move(Main.Direction.LEFT));

        // Board and score should remain unchanged.
        board = game.getBoard();
        assertEquals(2, board[0][0]);
        assertEquals(0, board[0][1]);
        assertEquals(0, board[0][2]);
        assertEquals(0, board[0][3]);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Set a board containing a 2048 tile and disable spawn.
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // isWon() should return true deterministically.
        assertTrue(game.isWon());
    }
}