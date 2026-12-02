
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

        // Main.main does not leave any persistent static state, so we focus on Game here.
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Check that the board has exactly two non-zero tiles and the score is 0.
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "The board must have exactly two non-zero tiles after initialization.");
        assertEquals(0, score, "The score must be 0 after initialization.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set up a board with a single row that can be merged left.
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left and check the board and score.
        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Expected board state: [4, 2, 0, 0]
        // Expected score increase: 4
        assertTrue(moved, "The move should have changed the board.");
        assertEquals(4, boardAfterMove[0][0], "The first tile should be 4 after merging.");
        assertEquals(2, boardAfterMove[0][1], "The second tile should be 2 after merging.");
        assertEquals(0, boardAfterMove[0][2], "The third tile should be 0 after merging.");
        assertEquals(0, boardAfterMove[0][3], "The fourth tile should be 0 after merging.");
        assertEquals(4, scoreAfterMove, "The score should increase by 4 after merging.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set up a board where moving left is a no-op.
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left and check the board and score.
        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Expected board state remains: [2, 0, 0, 0]
        // Expected score remains: 0
        assertFalse(moved, "The move should not have changed the board.");
        assertEquals(2, boardAfterMove[0][0], "The first tile should remain 2 after no-op move.");
        assertEquals(0, boardAfterMove[0][1], "The second tile should remain 0 after no-op move.");
        assertEquals(0, boardAfterMove[0][2], "The third tile should remain 0 after no-op move.");
        assertEquals(0, boardAfterMove[0][3], "The fourth tile should remain 0 after no-op move.");
        assertEquals(0, scoreAfterMove, "The score should remain 0 after no-op move.");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set up a board where a 2048 tile exists.
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check the win condition.
        boolean won = game.isWon();

        // Expected: isWon() returns true.
        assertTrue(won, "The game should be won if a 2048 tile exists on the board.");
    }
}