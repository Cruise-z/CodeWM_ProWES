
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        // Initialize a new Game instance before each test
        game = new Main.Game();
    }

    @Test
    void testMainAndInitialStateInvariant() {
        // A01: Test that Main.main() returns headlessly
        Main.main(new String[]{}); // This should return immediately without side effects

        // A02: Test that new Game initializes correctly
        // A04: Check that the board has exactly two non-zero tiles and score is 0
        int[][] board = game.getBoard();
        assertEquals(0, game.getScore(), "Initial score should be 0");

        // Verify the board has exactly two non-zero tiles
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Initial board should have exactly two non-zero tiles");
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // A02: Create a new Game
        // A10: Set a board fixture with a known state where a single move can be tested
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // A08: Make a move to the LEFT
        assertTrue(game.move(Main.Direction.LEFT), "Move to the LEFT should return true");

        // A04: Check the resulting board state
        board = game.getBoard();
        assertArrayEquals(new int[]{4, 2, 0, 0}, board[0], "Row should be [4, 2, 0, 0]");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[1], "Row should be [0, 0, 0, 0]");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[2], "Row should be [0, 0, 0, 0]");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[3], "Row should be [0, 0, 0, 0]");

        // A05: Check that the score increased correctly
        assertEquals(4, game.getScore(), "Score after merging [2, 2, 2, 0] into [4, 2, 0, 0] should be 4");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // A02: Create a new Game
        // A10: Set a board fixture with a known state where a move is a no-op
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // A08: Make a move to the LEFT
        assertFalse(game.move(Main.Direction.LEFT), "Move to the LEFT should return false for a no-op");

        // A04: Check that the board state did not change
        board = game.getBoard();
        assertArrayEquals(new int[]{2, 0, 0, 0}, board[0], "Row should remain [2, 0, 0, 0]");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[1], "Row should remain [0, 0, 0, 0]");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[2], "Row should remain [0, 0, 0, 0]");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[3], "Row should remain [0, 0, 0, 0]");

        // A05: Check that the score remained unchanged
        assertEquals(0, game.getScore(), "Score should remain 0 for a no-op move");

        // No new tiles should have spawned
    }

    @Test
    void testWinDetection() {
        // A02: Create a new Game
        // A10: Set a board fixture with a 2048 tile
        int[][] fixtureBoard = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 2048}
        };
        game.setBoardFixture(fixtureBoard, false);

        // A06: Check that the game is won
        assertTrue(game.isWon(), "The game should be won with a 2048 tile");
    }
}