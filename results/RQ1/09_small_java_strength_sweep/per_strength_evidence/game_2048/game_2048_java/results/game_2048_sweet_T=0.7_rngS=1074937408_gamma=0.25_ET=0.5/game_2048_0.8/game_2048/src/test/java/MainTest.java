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
        // A01 = public static void main(String[] args)
        // A02 = public Game()
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Main.main does not affect the test state, so we just check the Game object directly
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Check that there are exactly two non-zero tiles and the score is 0
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, score, "The initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a fixture with a specific board configuration
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Perform a move to the left
        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Check that the board changed correctly and the score was updated properly
        assertTrue(moveResult, "The move should have changed the board.");
        assertEquals(4, boardAfterMove[0][0], "The first tile should be 4 after merging.");
        assertEquals(2, boardAfterMove[0][1], "The second tile should be 2 after merging.");
        assertEquals(0, boardAfterMove[0][2], "The third tile should be 0 after merging.");
        assertEquals(0, boardAfterMove[0][3], "The fourth tile should be 0 after merging.");
        assertEquals(4, scoreAfterMove, "The score should have increased by 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a fixture with a specific board configuration
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        // Perform a move to the left
        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Check that the board did not change and the score remained 0
        assertFalse(moveResult, "The move should have been a no-op.");
        assertEquals(2, boardAfterMove[0][0], "The first tile should still be 2.");
        assertEquals(0, boardAfterMove[0][1], "The second tile should still be 0.");
        assertEquals(0, boardAfterMove[0][2], "The third tile should still be 0.");
        assertEquals(0, boardAfterMove[0][3], "The fourth tile should still be 0.");
        assertEquals(0, scoreAfterMove, "The score should remain 0.");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set a fixture with a 2048 tile
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Check that the game is won
        assertTrue(game.isWon(), "The game should be won with a 2048 tile present.");
    }
}