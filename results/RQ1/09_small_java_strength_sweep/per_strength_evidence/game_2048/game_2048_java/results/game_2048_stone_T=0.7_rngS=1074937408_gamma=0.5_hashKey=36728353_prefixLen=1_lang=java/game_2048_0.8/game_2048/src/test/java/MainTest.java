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
        // Main.main(String[] args) is headless and does not leave persistent static state.
        Main.main(new String[0]);

        // After creating a Game, board has exactly two non-zero tiles and score is 0.
        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set fixture row [2,2,2,0] and spawn disabled.
        game.setBoardFixture(new int[][] {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Move LEFT results in row [4,2,0,0] and score increases by 4.
        assertTrue(game.move(Main.Direction.LEFT));
        int[][] boardAfterMove = game.getBoard();
        assertArrayEquals(new int[][] {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, boardAfterMove);
        assertEquals(4, game.getScore());

        // No additional spawn occurs.
        assertFalse(game.move(Main.Direction.LEFT));
        int[][] boardAfterNoOp = game.getBoard();
        assertArrayEquals(new int[][] {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, boardAfterNoOp);
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set fixture row [2,0,0,0] and spawn enabled.
        game.setBoardFixture(new int[][] {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, true);

        // Move LEFT is a no-op: board unchanged and score unchanged (0).
        assertFalse(game.move(Main.Direction.LEFT));
        int[][] boardAfterNoOp = game.getBoard();
        assertArrayEquals(new int[][] {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, boardAfterNoOp);
        assertEquals(0, game.getScore());

        // No tile spawns on a no-op.
        assertFalse(game.move(Main.Direction.LEFT));
        int[][] boardAfterAnotherNoOp = game.getBoard();
        assertArrayEquals(new int[][] {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, boardAfterAnotherNoOp);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Set a board containing a 2048 tile and spawn disabled.
        game.setBoardFixture(new int[][] {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // isWon() returns true deterministically.
        assertTrue(game.isWon());
    }
}