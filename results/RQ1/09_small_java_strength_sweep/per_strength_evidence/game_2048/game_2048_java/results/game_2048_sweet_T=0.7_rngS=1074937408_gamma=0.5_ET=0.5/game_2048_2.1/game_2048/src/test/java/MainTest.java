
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

        // Main.main does not modify the game state directly, so we check the initial state of a new Game
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Check that the board has exactly two non-zero tiles and score is 0
        int nonZeroTiles = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTiles++;
                }
            }
        }
        assertEquals(2, nonZeroTiles, "The board should have exactly two non-zero tiles after initialization.");
        assertEquals(0, score, "The score should be 0 after initialization.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set up a board with a single row that can be merged left without double merging
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Perform a left move
        boolean moved = game.move(Main.Direction.LEFT);
        assertTrue(moved, "The move should have changed the board.");

        // Verify the new board state and score
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] boardAfterMove = game.getBoard();
        assertEquals(4, game.getScore(), "The score should increase by 4 after the merge.");
        assertArrayEquals(expectedBoard, boardAfterMove, "The board state is incorrect after the merge.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set up a board where a left move is a no-op
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Perform a left move
        boolean moved = game.move(Main.Direction.LEFT);
        assertFalse(moved, "The move should be a no-op.");

        // Verify the board state and score remain unchanged
        int[][] boardAfterMove = game.getBoard();
        assertEquals(0, game.getScore(), "The score should remain 0 after the no-op move.");
        assertArrayEquals(fixtureBoard, boardAfterMove, "The board state should remain unchanged after the no-op move.");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set up a board with a 2048 tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check that the game is won
        assertTrue(game.isWon(), "The game should be in a won state with a 2048 tile.");
    }
}