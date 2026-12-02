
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
        assertEquals(0, game.getScore(), "Score should be 0 at the start.");

        // Check that there are exactly two non-zero tiles on the board
        int nonZeroTiles = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTiles++;
                }
            }
        }
        assertEquals(2, nonZeroTiles, "There should be exactly two non-zero tiles on the board.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a board fixture with a single row that can be merged without double merging
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Perform a LEFT move
        assertTrue(game.move(Main.Direction.LEFT), "The move should be successful and change the board.");

        // Verify the expected board state after the merge
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "The board state is incorrect after the LEFT move.");

        // Verify the score after the merge
        assertEquals(4, game.getScore(), "The score should increase by 4 after merging two tiles of value 2.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a board fixture with a single row that cannot be merged
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Perform a LEFT move
        assertFalse(game.move(Main.Direction.LEFT), "The move should be a no-op and not change the board.");

        // Verify the board state remains unchanged
        assertArrayEquals(fixtureBoard, game.getBoard(), "The board state should remain unchanged after a no-op LEFT move.");

        // Verify the score remains unchanged
        assertEquals(0, game.getScore(), "The score should remain 0 after a no-op LEFT move.");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set a board fixture with a 2048 tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check the win condition
        assertTrue(game.isWon(), "The game should be won with a 2048 tile.");
    }
}