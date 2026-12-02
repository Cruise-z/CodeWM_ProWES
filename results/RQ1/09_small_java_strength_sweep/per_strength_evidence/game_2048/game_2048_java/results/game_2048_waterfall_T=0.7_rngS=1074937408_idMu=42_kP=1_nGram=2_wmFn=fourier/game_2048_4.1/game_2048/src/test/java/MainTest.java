import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        // This test ensures that creating a new Game object initializes the board with exactly two non-zero tiles and a score of 0.
        Main.Game game = new Main.Game();
        int[][] board = game.getBoard();
        int score = game.getScore();
        assertEquals(0, score, "Initial score should be 0");

        // Count the number of non-zero tiles
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Exactly two non-zero tiles should be present on the board");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // This test ensures that moving LEFT merges tiles correctly and updates the score accordingly.
        // Disable spawn to ensure only the fixture tiles are involved in the move.
        Main.Game game = new Main.Game();
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);
        
        assertTrue(game.move(Main.Direction.LEFT), "Move should return true as the board changes");
        int[][] expectedBoardAfterMove = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertEquals(expectedBoardAfterMove, game.getBoard(), "Board state should match expected state after move");
        assertEquals(4, game.getScore(), "Score should increase by 4 after the merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // This test ensures that a no-op move does not change the board or score, and no tile is spawned.
        Main.Game game = new Main.Game();
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        assertFalse(game.move(Main.Direction.LEFT), "Move should return false as the board does not change");
        assertEquals(fixture, game.getBoard(), "Board state should remain unchanged after no-op move");
        assertEquals(0, game.getScore(), "Score should remain unchanged after no-op move");
    }

    @Test
    public void testWinDetection() {
        // This test ensures that the game correctly detects a win condition when a 2048 tile is present.
        Main.Game game = new Main.Game();
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);
        
        assertTrue(game.isWon(), "Game should be won with a 2048 tile present on the board");
    }
}