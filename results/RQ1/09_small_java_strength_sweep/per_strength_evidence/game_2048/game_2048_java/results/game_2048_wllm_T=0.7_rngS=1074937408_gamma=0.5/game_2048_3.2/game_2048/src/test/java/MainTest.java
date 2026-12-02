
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
        // A01: Test that Main.main() initializes a new Game
        Main.main(new String[]{});

        // A02: Test that the Game is initialized with the correct board size and score
        assertEquals(0, game.getScore(), "Initial score should be 0");

        // A04: Test that the board has exactly two non-zero tiles after initialization
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Initial board should have exactly two non-zero tiles");
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // A02: Create a new Game
        // A10: Set a board fixture with a single row that can be merged
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // A08: Move LEFT
        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should return true if the board changes");

        // A04: Check the board state after the move
        board = game.getBoard();
        assertEquals(4, board[0][0], "First tile should be 4 after merging");
        assertEquals(2, board[0][1], "Second tile should be 2 after merging");
        assertEquals(0, board[0][2], "Third tile should be 0 after merging");
        assertEquals(0, board[0][3], "Fourth tile should be 0 after merging");
        assertEquals(0, board[1][0], "Row 2 should be unchanged");
        assertEquals(0, board[2][0], "Row 3 should be unchanged");
        assertEquals(0, board[3][0], "Row 4 should be unchanged");

        // A05: Check the score after the merge
        assertEquals(4, game.getScore(), "Score should increase by 4 after the merge");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // A02: Create a new Game
        // A10: Set a board fixture with a single row that cannot be merged and spawn disabled
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // A08: Move LEFT
        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should return false if the board does not change");

        // A04: Check the board state after the move
        board = game.getBoard();
        assertEquals(2, board[0][0], "First tile should remain 2 after no-op");
        assertEquals(0, board[0][1], "Second tile should remain 0 after no-op");
        assertEquals(0, board[0][2], "Third tile should remain 0 after no-op");
        assertEquals(0, board[0][3], "Fourth tile should remain 0 after no-op");
        assertEquals(0, board[1][0], "Row 2 should remain unchanged");
        assertEquals(0, board[2][0], "Row 3 should remain unchanged");
        assertEquals(0, board[3][0], "Row 4 should remain unchanged");

        // A05: Check the score after the no-op
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op");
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

        // A06: Check for win condition
        assertTrue(game.isWon(), "isWon() should return true when there is a 2048 tile");
    }
}