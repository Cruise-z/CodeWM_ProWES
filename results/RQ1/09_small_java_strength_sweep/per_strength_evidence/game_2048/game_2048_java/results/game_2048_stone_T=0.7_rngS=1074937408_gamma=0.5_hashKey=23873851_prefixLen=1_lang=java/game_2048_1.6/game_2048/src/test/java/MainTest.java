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

        // Main.main(String[] args) should not affect game state in tests, so we directly test Game().
        int[][] board = game.getBoard();
        int score = game.getScore();

        // After creating a Game, board has exactly two non-zero tiles and score is 0.
        assertEquals(0, score, "Initial score should be 0");

        int nonZeroTilesCount = 0;
        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount, "There should be exactly two non-zero tiles on the board");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set up a fixture with a row [2,2,2,0] and spawn disabled
        int[][] fixture = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Move LEFT
        boolean moved = game.move(Main.Direction.LEFT);

        // Verify the board is [4, 2, 0, 0]
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        int[][] actualBoard = game.getBoard();
        assertArrayEquals(expectedBoard, actualBoard, "Board after moving LEFT should be [4, 2, 0, 0]");

        // Verify score increased by 4
        int score = game.getScore();
        assertEquals(4, score, "Score after moving LEFT should be 4");

        // Verify no additional spawn occurred
        boolean spawnHappened = moved && game.spawnEnabled;
        assertFalse(spawnHappened, "No spawn should occur after a no-op move");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set up a fixture with a row [2,0,0,0] and spawn enabled
        int[][] fixture = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        // Move LEFT
        boolean moved = game.move(Main.Direction.LEFT);

        // Verify the board is unchanged
        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        int[][] actualBoard = game.getBoard();
        assertArrayEquals(expectedBoard, actualBoard, "Board after moving LEFT should remain [2, 0, 0, 0]");

        // Verify score is unchanged
        int score = game.getScore();
        assertEquals(0, score, "Score after moving LEFT should remain 0");

        // Verify no spawn occurred
        boolean spawnHappened = moved && game.spawnEnabled;
        assertFalse(spawnHappened, "No spawn should occur after a no-op move");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set up a fixture with a 2048 tile and spawn disabled
        int[][] fixture = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Check if the game is won
        boolean won = game.isWon();

        // Verify isWon() returns true
        assertTrue(won, "isWon() should return true when a 2048 tile is present");
    }
}