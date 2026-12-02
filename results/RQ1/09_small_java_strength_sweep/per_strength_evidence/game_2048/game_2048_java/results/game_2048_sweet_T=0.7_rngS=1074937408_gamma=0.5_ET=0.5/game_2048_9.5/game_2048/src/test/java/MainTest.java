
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

        // Main.main does not modify the game state directly in this test.
        assertEquals(0, game.getScore(), "Initial score should be 0");
        int[][] board = game.getBoard();
        // Check that there are exactly two non-zero tiles on the board.
        int nonZeroCells = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] != 0) {
                    nonZeroCells++;
                }
            }
        }
        assertEquals(2, nonZeroCells, "There should be exactly two non-zero tiles on the board after initialization");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Setup a board where a single move can be made, which should result in a single merge and score accumulation.
        int[][] boardSetup = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardSetup, false);

        // Move Left
        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should result in a change to the board.");

        // Verify the board state.
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertTrue(Arrays.deepEquals(expectedBoard, game.getBoard()), "Board should match the expected state after a single move LEFT.");
        
        // Verify the score accumulation.
        assertEquals(4, game.getScore(), "Score should be 4 after merging two tiles of value 2.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Setup a board where a move results in no action, meaning no tiles move and score does not change.
        int[][] boardSetup = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardSetup, true);

        // Move Left
        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should be a no-op and should not change the board.");

        // Verify the board state.
        assertTrue(Arrays.deepEquals(boardSetup, game.getBoard()), "Board should remain unchanged after a no-op move LEFT.");
        
        // Verify the score accumulation.
        assertEquals(0, game.getScore(), "Score should remain 0 after a no-op move LEFT.");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Setup a board where a win condition is met, i.e., a tile has the value 2048.
        int[][] boardSetup = {
            {1024, 0, 0, 0},
            {512, 0, 0, 0},
            {512, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardSetup, false);

        // Make a move to achieve the winning tile.
        assertTrue(game.move(Main.Direction.RIGHT), "Move RIGHT should result in a change to the board.");

        // Verify the win condition.
        assertTrue(game.isWon(), "The game should be won if any tile has the value 2048.");
    }
}