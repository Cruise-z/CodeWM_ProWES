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

        // Check that the board has exactly two non-zero tiles and score is 0
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "The board should have exactly two non-zero tiles.");
        assertEquals(0, score, "The score should be 0 initially.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a fixture with a row [2, 2, 2, 0] and disable spawn
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Move left
        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Check that the board is [4, 2, 0, 0] and score is 4
        assertTrue(moved, "The move should have changed the board.");
        assertArrayEquals(new int[]{4, 2, 0, 0}, boardAfterMove[0], "The first row of the board should be [4, 2, 0, 0] after moving left.");
        assertEquals(4, scoreAfterMove, "The score should be 4 after merging two 2s into a 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a fixture with a row [2, 0, 0, 0] and enable spawn
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        // Move left
        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Check that the board is unchanged and score is 0
        assertFalse(moved, "The move should not have changed the board.");
        assertArrayEquals(new int[]{2, 0, 0, 0}, boardAfterMove[0], "The first row of the board should remain [2, 0, 0, 0] after a no-op move.");
        assertEquals(0, scoreAfterMove, "The score should remain 0 after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set a fixture with a 2048 tile and disable spawn
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Check that the game is won
        boolean isWon = game.isWon();
        assertTrue(isWon, "The game should be won if there is a 2048 tile.");
    }
}