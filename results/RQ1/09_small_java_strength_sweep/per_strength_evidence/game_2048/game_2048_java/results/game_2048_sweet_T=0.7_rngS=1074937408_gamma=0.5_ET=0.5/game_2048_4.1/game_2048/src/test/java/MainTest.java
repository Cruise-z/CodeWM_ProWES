
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        // Initialize a new Game instance before each test
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // A01 = public static void main(String[] args)
        // A02 = public Game()
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Since Main.main does not return anything, we only test the Game initialization
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Verify that the board has exactly two non-zero tiles and the score is 0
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

        // Set up a board with a single row containing [2, 2, 2, 0] and disable post-move spawn
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left, which should result in [4, 2, 0, 0] and score should increase by 4
        assertTrue(game.move(Main.Direction.LEFT), "The move should result in a change to the board.");

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertTrue(Arrays.deepEquals(expectedBoard, game.getBoard()), "The board after the move should be [4, 2, 0, 0].");
        assertEquals(4, game.getScore(), "The score should increase by 4 after the move.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set up a board with a single row containing [2, 0, 0, 0] and enable post-move spawn
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left, which should result in no change to the board
        assertFalse(game.move(Main.Direction.LEFT), "The move should be a no-op and should not change the board.");

        // Verify that the board is unchanged and the score is still 0
        assertTrue(Arrays.deepEquals(fixtureBoard, game.getBoard()), "The board should remain unchanged after the no-op move.");
        assertEquals(0, game.getScore(), "The score should remain 0 after the no-op move.");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set up a board with a single tile containing 2048 and disable post-move spawn
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Verify that the game is won
        assertTrue(game.isWon(), "The game should be won if there is a 2048 tile on the board.");
    }
}