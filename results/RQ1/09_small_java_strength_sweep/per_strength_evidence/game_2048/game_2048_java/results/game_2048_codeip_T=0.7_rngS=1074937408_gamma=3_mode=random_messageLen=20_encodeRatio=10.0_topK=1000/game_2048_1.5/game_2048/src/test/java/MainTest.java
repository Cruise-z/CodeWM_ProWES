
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

        // Main.main(String[] args) does not affect the game state directly, so we only test the game initialization here.
        int[][] board = game.getBoard();
        int score = game.getScore();

        assertEquals(0, score, "Initial score should be 0");

        // Count the number of non-zero tiles
        int nonZeroTiles = 0;
        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTiles++;
                }
            }
        }

        assertEquals(2, nonZeroTiles, "There should be exactly two non-zero tiles initially");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a fixture where a single merge should occur
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Move left
        boolean boardChanged = game.move(Main.Direction.LEFT);

        assertTrue(boardChanged, "Board should have changed after moving left");

        // Verify the board after the move
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match expected state after merging");

        // Verify the score
        assertEquals(4, game.getScore(), "Score should have increased by 4 after the merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a fixture where no move should occur
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        // Move left
        boolean boardChanged = game.move(Main.Direction.LEFT);

        assertFalse(boardChanged, "Board should not have changed after a no-op move");

        // Verify the board remains the same
        assertArrayEquals(boardFixture, game.getBoard(), "Board should remain unchanged after a no-op move");

        // Verify the score remains the same
        assertEquals(0, game.getScore(), "Score should remain 0 after a no-op move");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set a fixture with a 2048 tile
        int[][] boardFixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Check if the game is won
        assertTrue(game.isWon(), "Game should be won with a 2048 tile present");
    }
}