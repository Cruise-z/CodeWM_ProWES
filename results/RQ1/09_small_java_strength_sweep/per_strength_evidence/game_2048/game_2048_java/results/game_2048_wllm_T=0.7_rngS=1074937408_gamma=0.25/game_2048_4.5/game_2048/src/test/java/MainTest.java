
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        // Construct a new game before each test to ensure a clean state
        this.game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // Main.main does not return anything, so we focus on game construction
        // After creating a Game, board has exactly two non-zero tiles and score is 0.
        int[][] board = this.game.getBoard();
        int nonZeroTileCount = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) nonZeroTileCount++;
            }
        }
        assertEquals(2, nonZeroTileCount);
        assertEquals(0, this.game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a board state that allows a single merge and ensures no additional moves change it further.
        // With fixture row [2,2,2,0] and spawn disabled, move LEFT results in row [4,2,0,0] and score increases by 4.
        // No additional spawn occurs.
        this.game.setBoardFixture(new int[][] {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false);

        assertTrue(this.game.move(Main.Direction.LEFT));

        // Verify board state after merge and score
        int[][] board = this.game.getBoard();
        assertEquals(4, board[0][0]);
        assertEquals(2, board[0][1]);
        assertEquals(0, board[0][2]);
        assertEquals(0, board[0][3]);
        assertEquals(4, this.game.getScore());

        // Additional move (no change or spawn)
        assertFalse(this.game.move(Main.Direction.LEFT));
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a board state that results in a no-op when moving.
        // With fixture row [2,0,0,0] and spawn enabled, move LEFT does nothing: board unchanged and score unchanged.
        // No tile spawns on a no-op.
        this.game.setBoardFixture(new int[][] {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, true);

        assertFalse(this.game.move(Main.Direction.LEFT));

        // Verify board state is unchanged
        int[][] board = this.game.getBoard();
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                assertEquals(((r == 0 && c == 0) ? 2 : 0), board[r][c]);
            }
        }

        // Verify no points have been added to the score
        assertEquals(0, this.game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Setup a board state that contains the winning tile.
        // With a board containing a 2048 tile and spawn disabled, isWon returns true.
        this.game.setBoardFixture(new int[][] {
                {1024, 1024, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false);

        // Verify game win condition is detected
        assertFalse(this.game.isWon());
        this.game.move(Main.Direction.LEFT);
        assertTrue(this.game.isWon());
    }
}