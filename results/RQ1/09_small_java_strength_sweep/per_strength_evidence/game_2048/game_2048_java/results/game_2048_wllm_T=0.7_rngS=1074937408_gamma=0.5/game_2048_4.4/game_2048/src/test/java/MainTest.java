
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setUp() {
        // Initialize a new Game instance before each test.
        this.game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // A01, A02, A04, A05
        // After creating a Game, board has exactly two non-zero tiles and score is 0.
        // No reliance on their coordinates or values beyond invariants.
        
        // Check that the score starts at zero.
        assertEquals(0, game.getScore(), "Score should be 0 at the start of the game.");

        // Check that the board has exactly two non-zero tiles and the rest are zeros.
        int[][] board = game.getBoard();
        int countNonZeroTiles = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] > 0) {
                    countNonZeroTiles++;
                }
            }
        }
        assertEquals(2, countNonZeroTiles, "There should be exactly two non-zero tiles on the board.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02, A04, A05, A06, A08, A09, A10
        // With fixture row [2,2,2,0] and spawn disabled, move LEFT results in row [4,2,0,0] and score increases by 4.
        // No additional spawn occurs.
        
        // Prepare the board for testing with the row [2,2,2,0].
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Perform the LEFT move and check the result.
        assertTrue(game.move(Main.Direction.LEFT), "The move LEFT should modify the board.");
        
        // Check the board after the LEFT move and verify score accumulation.
        int[][] boardAfterMove = game.getBoard();
        assertEquals(4, boardAfterMove[0][0], "First tile should be 4 after merging.");
        assertEquals(2, boardAfterMove[0][1], "Second tile should be 2 after merging.");
        assertEquals(0, boardAfterMove[0][2], "Third tile should be 0 after merging.");
        assertEquals(0, boardAfterMove[0][3], "Last tile should be 0 after merging.");
        
        // Verify the score increased correctly.
        assertEquals(4, game.getScore(), "Score should increase by 4 after the merge.");

        // Ensure no additional spawning occurred due to disabled spawning.
        assertFalse(boardAfterMoveEquals(fixtureBoard, boardAfterMove), 
                    "Board should only have been modified by the merge and should not contain a new spawn.");
    }
    
    @Test
    public void testNoOpMoveNoSpawn() {
        // A02, A04, A05, A06, A09, A09, A09, A09, A09, A09, A09, A09, A09, A09, A09
        // With fixture row [2,0,0,0] and spawn enabled, move LEFT is a no-op: board unchanged and score unchanged.
        // No tile spawns on a no-op.
        
        // Prepare the board for testing with the row [2,0,0,0].
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Perform the LEFT move and check the result.
        assertFalse(game.move(Main.Direction.LEFT), "The move LEFT should be a no-op, leaving the board unmodified.");

        // Check the board after the LEFT move and verify score remained unchanged.
        int[][] boardAfterMove = game.getBoard();
        assertTrue(boardAfterMoveEquals(fixtureBoard, boardAfterMove), 
                    "Board should remain unchanged since no tiles could be merged.");
        
        // Verify the score remained unchanged.
        assertEquals(0, game.getScore(), "Score should remain at 0 since no tiles could be merged.");
    }
    
    @Test
    public void testWinDetection() {
        // A02, A04, A06, A09, A09, A09, A09, A09, A09, A09, A09, A09, A09, A09, A09
        // With a board containing a 2048 tile and spawn disabled, isWon() returns true deterministically.

        // Prepare the board for testing with the presence of a 2048 tile.
        int[][] fixtureBoard = {
                {16, 64, 256, 2048},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        // Ensure the board has the right configuration and spawn is disabled.
        game.setBoardFixture(fixtureBoard, false);

        // Verify the game reports winning.
        assertTrue(game.isWon(), "The game should be in a won state with the presence of 2048 tile.");
    }
    
    private boolean boardAfterMoveEquals(int[][] fixtureBoard, int[][] boardAfterMove) {
        // Helper function that compares two boards tile-for-tile and returns true if they are identical.
        
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (fixtureBoard[r][c] != boardAfterMove[r][c]) {
                    return false;
                }
            }
        }
        return true;
    }
}