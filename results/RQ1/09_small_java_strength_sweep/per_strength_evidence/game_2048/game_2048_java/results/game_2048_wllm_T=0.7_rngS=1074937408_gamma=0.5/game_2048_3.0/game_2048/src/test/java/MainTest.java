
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
        // A02: Setup a fixture with board row [2,2,2,0]
        // A10: Set the board using setBoardFixture
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // A08: Make a move LEFT
        boolean moved = game.move(Main.Direction.LEFT);
        assertTrue(moved, "Move LEFT should return true");

        // A04: Check the board after the move
        board = game.getBoard();
        assertEquals(4, board[0][0], "First tile should be 4 after merging");
        assertEquals(2, board[0][1], "Second tile should be 2 after merging");
        assertEquals(0, board[0][2], "Third tile should be 0");
        assertEquals(0, board[0][3], "Fourth tile should be 0");

        // A05: Check the score after the merge
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // A02: Setup a fixture with board row [2,0,0,0]
        // A10: Set the board using setBoardFixture
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // A08: Make a move LEFT
        boolean moved = game.move(Main.Direction.LEFT);
        assertFalse(moved, "Move LEFT should be a no-op and return false");

        // A04: Check the board after the move
        board = game.getBoard();
        assertEquals(2, board[0][0], "First tile should remain 2");
        assertEquals(0, board[0][1], "Second tile should remain 0");
        assertEquals(0, board[0][2], "Third tile should remain 0");
        assertEquals(0, board[0][3], "Fourth tile should remain 0");

        // A05: Check the score should remain unchanged
        assertEquals(0, game.getScore(), "Score should remain 0");
    }

    @Test
    void testWinDetection() {
        // A02: Setup a fixture with board row containing a 2048 tile
        // A10: Set the board using setBoardFixture
        int[][] fixtureBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // A06: Check that isWon() returns true
        assertTrue(game.isWon(), "isWon() should return true when there's a 2048 tile");
    }
}