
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

        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a fixture where a single merge is possible but no double merges
        int[][] boardFixture = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, false);

        // Perform a LEFT move
        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Check that the board changed correctly and score increased by the correct amount
        assertTrue(moved, "Move should have changed the board.");
        assertEquals(4, boardAfterMove[0][0], "First cell should be 4 after merge.");
        assertEquals(2, boardAfterMove[0][1], "Second cell should be 2 after merge.");
        assertEquals(0, boardAfterMove[0][2], "Third cell should be 0 after merge.");
        assertEquals(0, boardAfterMove[0][3], "Fourth cell should be 0 after merge.");
        assertEquals(4, scoreAfterMove, "Score should increase by 4 after merge.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a fixture where a move is a no-op
        int[][] boardFixture = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, true);

        // Perform a LEFT move
        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Check that the board did not change and score remained the same
        assertFalse(moved, "Move should not have changed the board.");
        assertEquals(2, boardAfterMove[0][0], "First cell should remain 2.");
        assertEquals(0, boardAfterMove[0][1], "Second cell should remain 0.");
        assertEquals(0, boardAfterMove[0][2], "Third cell should remain 0.");
        assertEquals(0, boardAfterMove[0][3], "Fourth cell should remain 0.");
        assertEquals(0, scoreAfterMove, "Score should remain 0.");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set a fixture where a 2048 tile exists
        int[][] boardFixture = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, false);

        // Check that the game is won
        boolean isWon = game.isWon();
        assertTrue(isWon, "Game should be won with a 2048 tile present.");
    }
}